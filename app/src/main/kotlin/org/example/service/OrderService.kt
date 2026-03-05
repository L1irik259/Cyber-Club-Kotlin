package org.example.service

import org.example.model.Order
import org.example.repository.OrderRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.NoSuchElementException

@Service
@Transactional(readOnly = true)
class OrderService(
    private val orderRepository: OrderRepository
) {

    fun getAll(): List<Order> = orderRepository.findAll()

    fun getById(id: Int): Order =
        orderRepository.findById(id)
            .orElseThrow { NoSuchElementException("Order with id=$id not found") }

    @Transactional
    fun create(order: Order): Order = orderRepository.save(order)

    @Transactional
    fun update(id: Int, order: Order): Order {
        val existing = getById(id)
        return orderRepository.save(order.copy(id = existing.id))
    }

    @Transactional
    fun delete(id: Int) {
        if (!orderRepository.existsById(id)) {
            throw NoSuchElementException("Order with id=$id not found")
        }
        orderRepository.deleteById(id)
    }
}