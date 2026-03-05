package org.example.service

import org.example.model.HostGroups
import org.example.repository.HostGroupsRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.NoSuchElementException

@Service
@Transactional(readOnly = true)
class HostGroupsService(
    private val hostGroupsRepository: HostGroupsRepository
) {

    fun getAll(): List<HostGroups> = hostGroupsRepository.findAll()

    fun getById(id: Int): HostGroups =
        hostGroupsRepository.findById(id)
            .orElseThrow { NoSuchElementException("HostGroup with id=$id not found") }

    @Transactional
    fun create(hostGroup: HostGroups): HostGroups =
        hostGroupsRepository.save(hostGroup)

    @Transactional
    fun update(id: Int, hostGroup: HostGroups): HostGroups {
        val existing = getById(id)
        return hostGroupsRepository.save(hostGroup.copy(id = existing.id))
    }

    @Transactional
    fun delete(id: Int) {
        if (!hostGroupsRepository.existsById(id)) {
            throw NoSuchElementException("HostGroup with id=$id not found")
        }
        hostGroupsRepository.deleteById(id)
    }
}