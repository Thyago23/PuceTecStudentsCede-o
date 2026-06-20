package com.pucetec_Cedeno.students.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

data class ErrorResponse(val timestamp: LocalDateTime, val message: String, val error: String)

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(
        StudentNotFoundException::class,
        ProfessorNotFoundException::class,
        SubjectNotFoundException::class,
        EnrollmentNotFoundException::class
    )
    fun handleNotFound(ex: RuntimeException): ResponseEntity<ErrorResponse> {
        val error = ErrorResponse(LocalDateTime.now(), ex.message ?: "No encontrado", "Not Found")
        return ResponseEntity(error, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequest(ex: BadRequestException): ResponseEntity<ErrorResponse> {
        val error = ErrorResponse(LocalDateTime.now(), ex.message ?: "Petición inválida", "Bad Request")
        return ResponseEntity(error, HttpStatus.BAD_REQUEST)
    }
}