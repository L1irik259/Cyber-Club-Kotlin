package org.example.model

import jakarta.persistence.*

@Entity
@Table(name = "users")
data class User (
    @Column(name = "id", nullable = false)
    var id : Int?,

    @Id 
    val userName : String,

    @Column(name = "user_group", nullable = false)
    val userGroup : String,

    @Column(name = "name", nullable = false)
    val name : String,

    @Column(name = "email", nullable = false)
    val email : String,

    @Column(name = "phone", nullable = false)
    val phone : String

    
) {
    constructor(userName : String,
        userGroup : String,
        name : String,
        email : String,
        phone : String) : this(null, userName, userGroup, name, email, phone)

    constructor() : this(null, "", "", "", "", "")
}