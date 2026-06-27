package com.pucetec_Cedeno.students.entities

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "enrollments")
class Enrollment(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0L,
    var createdAt: LocalDateTime = LocalDateTime.now(),
    var status: String = "INSCRITO",

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    var student: Student? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    var subject: Subject? = null
)