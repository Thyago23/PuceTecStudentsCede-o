package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.SubjectRequest
import com.pucetec_Cedeno.students.dto.SubjectResponse
import com.pucetec_Cedeno.students.entities.Professor
import com.pucetec_Cedeno.students.entities.Subject
import com.pucetec_Cedeno.students.exceptions.BadRequestException
import com.pucetec_Cedeno.students.exceptions.ProfessorNotFoundException
import com.pucetec_Cedeno.students.exceptions.SubjectNotFoundException
import com.pucetec_Cedeno.students.repositories.ProfessorRepository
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
class SubjectServiceTest {

    @Mock
    private lateinit var subjectRepository: SubjectRepository

    @Mock
    private lateinit var professorRepository: ProfessorRepository

    @InjectMocks
    private lateinit var subjectService: SubjectService

    @Test
    fun `create guarda una materia correctamente con su profesor asignado`() {
        val request = SubjectRequest(name = "Arquitectura", code = "ARQ-01", professorId = 2L)
        val mockProfessor = Professor(id = 2L, name = "Dr. Paul", email = "paul@puce.edu.ec")
        val savedSubject = Subject(id = 1L, name = "Arquitectura", code = "ARQ-01", professor = mockProfessor)

        `when`(professorRepository.findById(2L)).thenReturn(Optional.of(mockProfessor))
        `when`(subjectRepository.save(any(Subject::class.java))).thenReturn(savedSubject)
        val response = subjectService.create(request)
        assertEquals("Arquitectura", response.name)
        assertEquals("ARQ-01", response.code)
    }

    @Test
    fun `create lanza BadRequestException si el nombre o codigo vienen vacios`() {
        val badRequest = SubjectRequest(name = "", code = "   ", professorId = 1L)
        assertThrows<BadRequestException> {
            subjectService.create(badRequest)
        }
    }

    @Test
    fun `create lanza ProfessorNotFoundException si el profesor asignado no existe`() {
        val request = SubjectRequest(name = "Estructuras", code = "EST-02", professorId = 99L)
        `when`(professorRepository.findById(99L)).thenReturn(Optional.empty())
        assertThrows<ProfessorNotFoundException> {
            subjectService.create(request)
        }
    }

    @Test
    fun `findAll retorna todas las materias`() {
        val list = listOf(Subject(id = 1L, name = "Materia 1", code = "M1", professor = null))
        `when`(subjectRepository.findAll()).thenReturn(list)
        val result = subjectService.findAll()
        assertEquals(1, result.size)
    }

    @Test
    fun `findById obtiene una materia por su id`() {
        val subject = Subject(id = 1L, name = "Dispositivos Móviles", code = "MOB-01", professor = null)
        `when`(subjectRepository.findById(1L)).thenReturn(Optional.of(subject))
        val response = subjectService.findById(1L)
        assertEquals("Dispositivos Móviles", response.name)
    }

    @Test
    fun `findById lanza SubjectNotFoundException si la materia no existe`() {
        `when`(subjectRepository.findById(99L)).thenReturn(Optional.empty())
        assertThrows<SubjectNotFoundException> {
            subjectService.findById(99L)
        }
    }

    @Test
    fun `update modifica la materia y valida el profesor`() {
        val id = 1L
        val request = SubjectRequest(name = "Software Avanzado", code = "DS-03", professorId = 2L)
        val mockProfessor = Professor(id = 2L, name = "Cristian", email = "cris@puce.edu.ec")
        val existingSubject = Subject(id = id, name = "Software Basico", code = "DS-01", professor = null)
        val updatedSubject = Subject(id = id, name = "Software Avanzado", code = "DS-03", professor = mockProfessor)

        `when`(subjectRepository.findById(id)).thenReturn(Optional.of(existingSubject))
        `when`(professorRepository.findById(2L)).thenReturn(Optional.of(mockProfessor))
        `when`(subjectRepository.save(any(Subject::class.java))).thenReturn(updatedSubject)
        val response = subjectService.update(id, request)
        assertEquals("Software Avanzado", response.name)
    }

    @Test
    fun `update lanza BadRequestException si los parametros son en blanco`() {
        val request = SubjectRequest(name = "", code = "CODE", professorId = 1L)
        assertThrows<BadRequestException> {
            subjectService.update(1L, request)
        }
    }

    @Test
    fun `update lanza SubjectNotFoundException si la materia no existe`() {
        val request = SubjectRequest(name = "Valid Name", code = "CODE", professorId = 1L)
        `when`(subjectRepository.findById(99L)).thenReturn(Optional.empty())
        assertThrows<SubjectNotFoundException> {
            subjectService.update(99L, request)
        }
    }

    @Test
    fun `delete borra la materia si existe`() {
        `when`(subjectRepository.existsById(1L)).thenReturn(true)
        assertDoesNotThrow {
            subjectService.delete(1L)
        }
    }

    @Test
    fun `delete lanza SubjectNotFoundException si no existe el ID`() {
        `when`(subjectRepository.existsById(99L)).thenReturn(false)
        assertThrows<SubjectNotFoundException> {
            subjectService.delete(99L)
        }
    }
}