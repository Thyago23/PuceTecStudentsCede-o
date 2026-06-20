package com.pucetec_Cedeno.students.repositories

import com.pucetec_Cedeno.students.entities.Professor
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProfessorRepository : JpaRepository<Professor, Long>