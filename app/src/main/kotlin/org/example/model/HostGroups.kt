package org.example.model

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty

@Entity
@Table(name = "host_groups")
data class HostGroups (
    @Id
    @JsonProperty("id")
    val id : Int, 

    @Column(name = "name", nullable = false)
    @JsonProperty("name")
    val name : String
) {
    constructor() : this(0, "")
}