package org.example.service

import org.example.model.Host
import org.example.repository.HostRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.NoSuchElementException

@Service
@Transactional(readOnly = true)
class HostService(
    private val hostRepository: HostRepository
) {

    fun getAll(): List<Host> = hostRepository.findAll()

    fun getById(id: Int): Host =
        hostRepository.findById(id)
            .orElseThrow { NoSuchElementException("Host with id=$id not found") }

    @Transactional
    fun create(host: Host): Host = hostRepository.save(host)

    @Transactional
    fun update(id: Int, host: Host): Host {
        val existing = getById(id)
        return hostRepository.save(host.copy(id = existing.id))
    }

    @Transactional
    fun delete(id: Int) {
        if (!hostRepository.existsById(id)) {
            throw NoSuchElementException("Host with id=$id not found")
        }
        hostRepository.deleteById(id)
    }
}