package org.example.service

import org.example.model.User
import org.example.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class UserService(
    private val userRepository: UserRepository
) {

    fun getAll(): List<User> = userRepository.findAll()

    fun getByUserName(userName: String): User =
        userRepository.findByUserName(userName)
            ?: throw NoSuchElementException("User with userName=$userName not found")

    @Transactional
    fun create(user: User): User = userRepository.save(user)

    @Transactional
    fun update(userName: String, user: User): User {
        val existing = getByUserName(userName)
        return userRepository.save(user.copy(userName = existing.userName))
    }
}