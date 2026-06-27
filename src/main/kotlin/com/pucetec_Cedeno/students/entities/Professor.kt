package com.pucetec_Cedeno.students.entities

import jakarta.persistence.*

@Entity
@Table(name = "professors")
class Professor(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0L,
    var name: String = "",
    var email: String = ""
)