package org.example.repository

import org.example.model.Order
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

// TODO: Добавить метод, который отвечает за поиск ПОСЛЕДНЕГО брони по userName  
@Repository
interface OrderRepository : JpaRepository<Order, Int> {
    fun findByUserName(userName: String): List<Order>
}