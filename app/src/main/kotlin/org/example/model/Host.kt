package org.example.model

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

@Entity
@Table(name = "host")
data class Host(
    @Id
    @JsonProperty("number")
    val number: Int,

    @Column(name = "name", nullable = false)
    @JsonProperty("name")
    val name: String,

    @Column(name = "host_group_id", nullable = false)
    @JsonProperty("hostGroupId")
    val hostGroupId: Int,

    @Column(name = "state", nullable = false)
    @JsonProperty("state")
    val state: Int,

    @Column(name = "icon_id")
    @JsonProperty("iconId")
    val iconId: Long?,

    @Column(name = "is_deleted", nullable = false)
    @JsonProperty("isDeleted")
    val isDeleted: Boolean,

    @Column(name = "modified_by_id", nullable = false)
    @JsonProperty("modifiedById")
    val modifiedById: Long,

    @Column(name = "modified_time", nullable = false)
    @JsonProperty("modifiedTime")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSS")
    val modifiedTime: LocalDateTime,

    @Column(name = "created_by_id")
    @JsonProperty("createdById")
    val createdById: Long?,

    @Column(name = "created_time")
    @JsonProperty("createdTime")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSS")
    val createdTime: LocalDateTime,

    @Column(name = "id", nullable = false)
    @JsonProperty("id")
    val id: Long
) {
    constructor() : this(0, "", 0, 0, null, false, 0, LocalDateTime.now(), null, LocalDateTime.now(), 0)
}