package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.ProfessorRequest
import com.pucetec_Cedeno.students.dto.ProfessorResponse
import com.pucetec_Cedeno.students.entities.Professor
import com.pucetec_Cedeno.students.exceptions.BadRequestException
import com.pucetec_Cedeno.students.exceptions.ProfessorNotFoundException
import com.pucetec_Cedeno.students.repositories.ProfessorRepository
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
class ProfessorServiceTest {

    @Mock
    private lateinit var repo: ProfessorRepository

    @InjectMocks
    private lateinit var service: ProfessorService

    @Test
    fun `create guarda un profesor exitosamente`() {
        val request = ProfessorRequest(name = "Dr. Armando", email = "armando@puce.edu.ec")
        val savedEntity = Professor(id = 1L, name = "Dr. Armando", email = "armando@puce.edu.ec")
        `when`(repo.save(any(Professor::class.java))).thenReturn(savedEntity)
        val response = service.create(request)
        assertEquals(1L, response.id)
        assertEquals("Dr. Armando", response.name)
    }

    @Test
    fun `create lanza BadRequestException si el nombre del profesor esta vacio`() {
        val request = ProfessorRequest(name = "", email = "docente@puce.edu.ec")
        assertThrows<BadRequestException> {
            service.create(request)
        }
    }

    @Test
    fun `findAll devuelve todos los profesores registrados`() {
        val list = listOf(Professor(id = 1L, name = "Prof 1", email = "p1@puce.edu.ec"))
        `when`(repo.findAll()).thenReturn(list)
        val response = service.findAll()
        assertEquals(1, response.size)
    }

    @Test
    fun `findById obtiene el profesor por id`() {
        val id = 5L
        val professor = Professor(id = id, name = "Ing. Isaac", email = "isaac@puce.edu.ec")
        `when`(repo.findById(id)).thenReturn(Optional.of(professor))
        val response = service.findById(id)
        assertEquals("Ing. Isaac", response.name)
    }

    @Test
    fun `findById lanza ProfessorNotFoundException si el profesor no existe`() {
        val id = 99L
        `when`(repo.findById(id)).thenReturn(Optional.empty())
        assertThrows<ProfessorNotFoundException> {
            service.findById(id)
        }
    }

    @Test
    fun `update modifica los datos del profesor existente`() {
        val id = 1L
        val request = ProfessorRequest(name = "Nombre Nuevo", email = "new@puce.edu.ec")
        val existing = Professor(id = id, name = "Nombre Viejo", email = "old@puce.edu.ec")
        val updated = Professor(id = id, name = "Nombre Nuevo", email = "new@puce.edu.ec")

        `when`(repo.findById(id)).thenReturn(Optional.of(existing))
        `when`(repo.save(any(Professor::class.java))).thenReturn(updated)
        val response = service.update(id, request)
        assertEquals("Nombre Nuevo", response.name)
    }

    @Test
    fun `update lanza BadRequestException si el nombre viene en blanco`() {
        val request = ProfessorRequest(name = "  ", email = "test@puce.edu.ec")
        assertThrows<BadRequestException> {
            service.update(1L, request)
        }
    }

    @Test
    fun `update lanza ProfessorNotFoundException si el id no existe`() {
        val id = 99L
        val request = ProfessorRequest(name = "Valido", email = "valido@puce.edu.ec")
        `when`(repo.findById(id)).thenReturn(Optional.empty())
        assertThrows<ProfessorNotFoundException> {
            service.update(id, request)
        }
    }

    @Test
    fun `delete remueve al profesor si existe`() {
        val id = 1L
        `when`(repo.existsById(id)).thenReturn(true)
        assertDoesNotThrow {
            service.delete(id)
        }
    }

    @Test
    fun `delete lanza ProfessorNotFoundException si el id no se encuentra`() {
        val id = 99L
        `when`(repo.existsById(id)).thenReturn(false)
        assertThrows<ProfessorNotFoundException> {
            service.delete(id)
        }
    }
}