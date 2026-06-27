package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.StudentRequest
import com.pucetec_Cedeno.students.dto.StudentResponse
import com.pucetec_Cedeno.students.entities.Student
import com.pucetec_Cedeno.students.exceptions.BadRequestException
import com.pucetec_Cedeno.students.exceptions.StudentNotFoundException
import com.pucetec_Cedeno.students.repositories.StudentRepository
import com.pucetec_Cedeno.students.mappers.toEntity
import com.pucetec_Cedeno.students.mappers.toResponse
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
class StudentServiceTest {

    @Mock
    private lateinit var repo: StudentRepository

    @InjectMocks
    private lateinit var service: StudentService

    @Test
    fun `create retorna estudiante exitosamente cuando los datos son validos`() {
        val request = StudentRequest(name = "Santiago Cedeño", email = "santiago@puce.edu.ec")
        val savedEntity = Student(id = 1L, name = "Santiago Cedeño", email = "santiago@puce.edu.ec")
        `when`(repo.save(any(Student::class.java))).thenReturn(savedEntity)
        val response = service.create(request)
        assertNotNull(response)
        assertEquals(1L, response.id)
        assertEquals("Santiago Cedeño", response.name)
    }

    @Test
    fun `create lanza BadRequestException cuando el nombre esta en blanco`() {
        val request = StudentRequest(name = "   ", email = "error@puce.edu.ec")
        assertThrows<BadRequestException> {
            service.create(request)
        }
    }

    @Test
    fun `findAll retorna una lista de estudiantes mapeados`() {
        val studentsList = listOf(
            Student(id = 1L, name = "Gabo", email = "gabo@puce.edu.ec"),
            Student(id = 2L, name = "Alexis", email = "alexis@puce.edu.ec")
        )
        `when`(repo.findAll()).thenReturn(studentsList)
        val response = service.findAll()
        assertEquals(2, response.size)
        assertEquals("Gabo", response[0].name)
        assertEquals("Alexis", response[1].name)
    }

    @Test
    fun `findById retorna el estudiante cuando el id existe`() {
        val studentId = 1L
        val student = Student(id = studentId, name = "Santiago", email = "santiago@puce.edu.ec")
        `when`(repo.findById(studentId)).thenReturn(Optional.of(student))
        val response = service.findById(studentId)

        assertEquals(studentId, response.id)
        assertEquals("Santiago", response.name)
    }

    @Test
    fun `findById lanza StudentNotFoundException cuando el id no existe`() {
        val nonExistentId = 99L
        `when`(repo.findById(nonExistentId)).thenReturn(Optional.empty())
        assertThrows<StudentNotFoundException> {
            service.findById(nonExistentId)
        }
    }

    @Test
    fun `update modifica y retorna el estudiante cuando el id existe y los datos son validos`() {
        val studentId = 1L
        val request = StudentRequest(name = "Gabo Actualizado", email = "gabo_new@puce.edu.ec")
        val existingEntity = Student(id = studentId, name = "Gabo Viejo", email = "gabo@puce.edu.ec")
        val updatedEntity = Student(id = studentId, name = "Gabo Actualizado", email = "gabo_new@puce.edu.ec")

        `when`(repo.findById(studentId)).thenReturn(Optional.of(existingEntity))
        `when`(repo.save(any(Student::class.java))).thenReturn(updatedEntity)
        val response = service.update(studentId, request)
        assertEquals("Gabo Actualizado", response.name)
        assertEquals("gabo_new@puce.edu.ec", response.email)
    }

    @Test
    fun `update lanza BadRequestException cuando el nuevo nombre esta en blanco`() {
        val studentId = 1L
        val request = StudentRequest(name = "", email = "gabo@puce.edu.ec")
        assertThrows<BadRequestException> {
            service.update(studentId, request)
        }
    }

    @Test
    fun `update lanza StudentNotFoundException cuando el id a actualizar no existe`() {
        val studentId = 99L
        val request = StudentRequest(name = "Nombre Valido", email = "test@puce.edu.ec")
        `when`(repo.findById(studentId)).thenReturn(Optional.empty())
        assertThrows<StudentNotFoundException> {
            service.update(studentId, request)
        }
    }

    @Test
    fun `delete elimina el estudiante exitosamente cuando existe`() {
        val studentId = 1L
        `when`(repo.existsById(studentId)).thenReturn(true)
        assertDoesNotThrow {
            service.delete(studentId)
        }
    }

    @Test
    fun `delete lanza StudentNotFoundException cuando el id a eliminar no existe`() {
        val studentId = 99L
        `when`(repo.existsById(studentId)).thenReturn(false)

        assertThrows<StudentNotFoundException> {
            service.delete(studentId)
        }
    }
}