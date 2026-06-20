package com.pucetec_Cedeno.students.services

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.entities.Enrollment
import com.pucetec_Cedeno.students.exceptions.*
import com.pucetec_Cedeno.students.mappers.*
import com.pucetec_Cedeno.students.repositories.*
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class EnrollmentService(
    private val repo: EnrollmentRepository,
    private val studentRepo: StudentRepository,
    private val subjectRepo: SubjectRepository
) {
    fun create(req: EnrollmentRequest): EnrollmentResponse {
        val student = studentRepo.findById(req.studentId).orElseThrow { StudentNotFoundException("Estudiante ${req.studentId} no existe.") }
        val subject = subjectRepo.findById(req.subjectId).orElseThrow { SubjectNotFoundException("Materia ${req.subjectId} no existe.") }
        val entity = Enrollment(createdAt = LocalDateTime.now(), status = "INSCRITO", student = student, subject = subject)
        return repo.save(entity).toResponse()
    }
    fun findAll(): List<EnrollmentResponse> = repo.findAll().map { it.toResponse() }
    fun findById(id: Long): EnrollmentResponse = repo.findById(id).orElseThrow { EnrollmentNotFoundException("Inscripción $id no encontrada.") }.toResponse()
    fun updateStatus(id: Long, req: EnrollmentStatusRequest): EnrollmentResponse {
        if (req.status.isBlank()) throw BadRequestException("El estado no puede estar vacío.")
        val entity = repo.findById(id).orElseThrow { EnrollmentNotFoundException("Inscripción $id no encontrada.") }
        entity.status = req.status
        return repo.save(entity).toResponse()
    }
    fun delete(id: Long) {
        if (!repo.existsById(id)) throw EnrollmentNotFoundException("Inscripción $id no encontrada.")
        repo.deleteById(id)
    }
}