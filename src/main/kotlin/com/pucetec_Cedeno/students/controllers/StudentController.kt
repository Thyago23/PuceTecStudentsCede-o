package com.pucetec_Cedeno.students.controllers

import com.pucetec_Cedeno.students.dto.*
import com.pucetec_Cedeno.students.services.StudentService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/students")
class StudentController(private val service: StudentService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody r: StudentRequest) = service.create(r)

    @GetMapping
    fun findAll() = service.findAll()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = service.findById(id)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody r: StudentRequest) = service.update(id, r)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = service.delete(id)
}