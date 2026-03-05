package org.example.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
data class Order (
    @Id
    val id : Int, 

    @Column(name = "user_name", nullable = false)
    val userName : String,

    @Column(name = "host_id", nullable = false)
    val hostId : Int,

    @Column(name = "start_time", nullable = false)
    val startTime : LocalDateTime, 

    @Column(name = "end_time", nullable = false)
    val endTime : LocalDateTime
) {
    constructor() : this(0, "", 0, LocalDateTime.now(), LocalDateTime.now())
}