package org.example.repository

import org.example.model.HostGroups
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface HostGroupsRepository : JpaRepository<HostGroups, Int> {
    fun findByName(name: String): HostGroups?
}