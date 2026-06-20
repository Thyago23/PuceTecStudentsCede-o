package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.entities.Subject
import com.pucetec_Cedeno.students.exceptions.*
import com.pucetec_Cedeno.students.mappers.*
import com.pucetec_Cedeno.students.repositories.*
import org.springframework.stereotype.Service

@Service
class SubjectService(private val repo: SubjectRepository, private val profRepo: ProfessorRepository) {
    fun create(req: SubjectRequest): SubjectResponse {
        if (req.name.isBlank()) throw BadRequestException("El nombre de la materia no puede estar en blanco.")
        if (req.code.isBlank()) throw BadRequestException("El código de la materia no puede estar en blanco.")
        val prof = profRepo.findById(req.professorId).orElseThrow { ProfessorNotFoundException("Profesor ${req.professorId} no existe.") }
        val entity = Subject(name = req.name, code = req.code, professor = prof)
        return repo.save(entity).toResponse()
    }
    fun findAll(): List<SubjectResponse> = repo.findAll().map { it.toResponse() }
    fun findById(id: Long): SubjectResponse = repo.findById(id).orElseThrow { SubjectNotFoundException("Materia $id no encontrada.") }.toResponse()
    fun update(id: Long, req: SubjectRequest): SubjectResponse {
        if (req.name.isBlank()) throw BadRequestException("El nombre de la materia no puede estar en blanco.")
        if (req.code.isBlank()) throw BadRequestException("El código de la materia no puede estar en blanco.")
        val entity = repo.findById(id).orElseThrow { SubjectNotFoundException("Materia $id no encontrada.") }
        val prof = profRepo.findById(req.professorId).orElseThrow { ProfessorNotFoundException("Profesor ${req.professorId} no existe.") }
        entity.name = req.name
        entity.code = req.code
        entity.professor = prof
        return repo.save(entity).toResponse()
    }
    fun delete(id: Long) {
        if (!repo.existsById(id)) throw SubjectNotFoundException("Materia $id no encontrada.")
        repo.deleteById(id)
    }
}