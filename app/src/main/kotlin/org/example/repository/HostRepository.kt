package org.example.repository

import org.example.model.Host
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface HostRepository : JpaRepository<Host, Int> {
    fun findByHostGroupId(id: Int): Host?
}