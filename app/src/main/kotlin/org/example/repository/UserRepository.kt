package org.example.repository

import org.example.model.User 
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, String> {
    fun findByUserName(userName: String): User?
    fun existsByUserName(userName: String): Boolean
    fun deleteByUserName(userName: String)
}
