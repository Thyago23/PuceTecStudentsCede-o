package com.pucetec_Cedeno.students.mappers

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.entities.*

fun Student.toResponse() = StudentResponse(id = id, name = name, email = email)
fun StudentRequest.toEntity() = Student(name = name, email = email)

fun Professor.toResponse() = ProfessorResponse(id = id, name = name, email = email)
fun ProfessorRequest.toEntity() = Professor(name = name, email = email)

fun Subject.toResponse() = SubjectResponse(id = id, name = name, code = code, professor = professor?.toResponse())

fun Enrollment.toResponse() = EnrollmentResponse(
    id = id,
    createdAt = createdAt,
    status = status,
    student = student?.toResponse(),
    subject = subject?.toResponse()
)