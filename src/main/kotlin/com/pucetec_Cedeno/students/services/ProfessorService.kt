package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.exceptions.*
import com.pucetec_Cedeno.students.mappers.*
import com.pucetec_Cedeno.students.repositories.ProfessorRepository
import org.springframework.stereotype.Service

@Service
class ProfessorService(private val repo: ProfessorRepository) {
    fun create(req: ProfessorRequest): ProfessorResponse {
        if (req.name.isBlank()) throw BadRequestException("El nombre no puede estar en blanco.")
        return repo.save(req.toEntity()).toResponse()
    }
    fun findAll(): List<ProfessorResponse> = repo.findAll().map { it.toResponse() }
    fun findById(id: Long): ProfessorResponse = repo.findById(id).orElseThrow { ProfessorNotFoundException("Profesor $id no existe.") }.toResponse()
    fun update(id: Long, req: ProfessorRequest): ProfessorResponse {
        if (req.name.isBlank()) throw BadRequestException("El nombre no puede estar en blanco.")
        val entity = repo.findById(id).orElseThrow { ProfessorNotFoundException("Profesor $id no existe.") }
        entity.name = req.name
        entity.email = req.email
        return repo.save(entity).toResponse()
    }
    fun delete(id: Long) {
        if (!repo.existsById(id)) throw ProfessorNotFoundException("Profesor $id no existe.")
        repo.deleteById(id)
    }
}