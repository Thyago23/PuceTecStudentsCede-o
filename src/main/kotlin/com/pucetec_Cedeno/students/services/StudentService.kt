package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.exceptions.*
import com.pucetec_Cedeno.students.mappers.*
import com.pucetec_Cedeno.students.repositories.StudentRepository
import org.springframework.stereotype.Service

@Service
class StudentService(private val repo: StudentRepository) {

    fun create(req: StudentRequest): StudentResponse {
        if (req.name.isBlank()) throw BadRequestException("El nombre no puede estar en blanco.")
        return repo.save(req.toEntity()).toResponse()
    }

    // Método recuperado para solucionar el error del Controller
    fun findAll(): List<StudentResponse> = repo.findAll().map { it.toResponse() }

    fun findById(id: Long): StudentResponse = repo.findById(id).orElseThrow {
        StudentNotFoundException("Estudiante $id no existe.")
    }.toResponse()

    fun update(id: Long, req: StudentRequest): StudentResponse {
        if (req.name.isBlank()) throw BadRequestException("El nombre no puede estar en blanco.")
        val entity = repo.findById(id).orElseThrow { StudentNotFoundException("Estudiante $id no existe.") }
        entity.name = req.name
        entity.email = req.email
        return repo.save(entity).toResponse()
    }

    fun delete(id: Long) {
        if (!repo.existsById(id)) throw StudentNotFoundException("Estudiante $id no existe.")
        repo.deleteById(id)
    }
}