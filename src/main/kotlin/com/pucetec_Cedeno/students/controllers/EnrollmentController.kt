package com.pucetec_Cedeno.students.controllers

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.services.EnrollmentService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/enrollments")
class EnrollmentController(private val service: EnrollmentService) {
    @PostMapping @ResponseStatus(HttpStatus.CREATED) fun create(@RequestBody r: EnrollmentRequest) = service.create(r)
    @GetMapping fun findAll() = service.findAll()
    @GetMapping("/{id}") fun findById(@PathVariable id: Long) = service.findById(id)
    @PutMapping("/{id}") fun updateStatus(@PathVariable id: Long, @RequestBody r: EnrollmentStatusRequest) = service.updateStatus(id, r)
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) fun delete(@PathVariable id: Long) = service.delete(id)
}