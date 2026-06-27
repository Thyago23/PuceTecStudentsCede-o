package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.EnrollmentRequest
import com.pucetec_Cedeno.students.dto.EnrollmentResponse
import com.pucetec_Cedeno.students.entities.Enrollment
import com.pucetec_Cedeno.students.entities.Student
import com.pucetec_Cedeno.students.entities.Subject
import com.pucetec_Cedeno.students.exceptions.EnrollmentNotFoundException
import com.pucetec_Cedeno.students.exceptions.StudentNotFoundException
import com.pucetec_Cedeno.students.exceptions.SubjectNotFoundException
import com.pucetec_Cedeno.students.repositories.EnrollmentRepository
import com.pucetec_Cedeno.students.repositories.StudentRepository
import com.pucetec_Cedeno.students.repositories.SubjectRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.ArgumentMatchers.any
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.junit.jupiter.MockitoExtension
import java.util.Optional

@ExtendWith(MockitoExtension::class)
class EnrollmentServiceTest {

    @Mock
    private lateinit var enrollmentRepository: EnrollmentRepository

    @Mock
    private lateinit var studentRepository: StudentRepository

    @Mock
    private lateinit var subjectRepository: SubjectRepository

    @InjectMocks
    private lateinit var enrollmentService: EnrollmentService

    @Test
    fun `create inscribe a un estudiante en una materia exitosamente`() {
        val request = EnrollmentRequest(studentId = 1L, subjectId = 2L)
        val mockStudent = Student(id = 1L, name = "Santiago", email = "santiago@puce.edu.ec")
        val mockSubject = Subject(id = 2L, name = "Desarrollo", code = "DES-01", professor = null)
        val savedEnrollment = Enrollment(id = 10L, student = mockStudent, subject = mockSubject, status = "ACTIVE")

        `when`(studentRepository.findById(1L)).thenReturn(Optional.of(mockStudent))
        `when`(subjectRepository.findById(2L)).thenReturn(Optional.of(mockSubject))
        `when`(enrollmentRepository.save(any(Enrollment::class.java))).thenReturn(savedEnrollment)
        val response = enrollmentService.create(request)
        assertNotNull(response)
        assertEquals(10L, response.id)
        assertEquals("ACTIVE", response.status)
    }

    @Test
    fun `create lanza StudentNotFoundException si el estudiante no existe`() {
        val request = EnrollmentRequest(studentId = 99L, subjectId = 2L)
        `when`(studentRepository.findById(99L)).thenReturn(Optional.empty())
        assertThrows<StudentNotFoundException> {
            enrollmentService.create(request)
        }
    }

    @Test
    fun `create lanza SubjectNotFoundException si la materia no existe`() {
        val request = EnrollmentRequest(studentId = 1L, subjectId = 88L)
        val mockStudent = Student(id = 1L, name = "Santiago", email = "s@puce.edu.ec")

        `when`(studentRepository.findById(1L)).thenReturn(Optional.of(mockStudent))
        `when`(subjectRepository.findById(88L)).thenReturn(Optional.empty())
        assertThrows<SubjectNotFoundException> {
            enrollmentService.create(request)
        }
    }

    @Test
    fun `findAll devuelve la lista completa de matriculas`() {
        val mockStudent = Student(id = 1L, name = "Santiago")
        val mockSubject = Subject(id = 2L, name = "Materia")
        val list = listOf(Enrollment(id = 1L, student = mockStudent, subject = mockSubject))
        `when`(enrollmentRepository.findAll()).thenReturn(list)
        val result = enrollmentService.findAll()
        assertEquals(1, result.size)
    }

    @Test
    fun `findById retorna la matricula solicitada`() {
        val mockStudent = Student(id = 1L, name = "Santiago")
        val mockSubject = Subject(id = 2L, name = "Materia")
        val enrollment = Enrollment(id = 1L, student = mockStudent, subject = mockSubject)
        `when`(enrollmentRepository.findById(1L)).thenReturn(Optional.of(enrollment))
        val response = enrollmentService.findById(1L)
        assertEquals(1L, response.id)
    }

    @Test
    fun `findById lanza EnrollmentNotFoundException si no existe`() {
        `when`(enrollmentRepository.findById(99L)).thenReturn(Optional.empty())
        assertThrows<EnrollmentNotFoundException> {
            enrollmentService.findById(99L)
        }
    }

    @Test
    fun `delete elimina el registro de matricula si existe`() {
        `when`(enrollmentRepository.existsById(1L)).thenReturn(true)
        assertDoesNotThrow {
            enrollmentService.delete(1L)
        }
    }

    @Test
    fun `delete lanza EnrollmentNotFoundException si el ID no es valido`() {
        `when`(enrollmentRepository.existsById(99L)).thenReturn(false)
        assertThrows<EnrollmentNotFoundException> {
            enrollmentService.delete(99L)
        }
    }
}