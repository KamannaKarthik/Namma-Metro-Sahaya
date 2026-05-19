package com.example.namma_metro.logic

import com.example.namma_metro.data.MetroNetwork
import com.example.namma_metro.data.Station
import java.util.*

object Pathfinder {

    fun findPath(startId: String, endId: String): List<Station>? {
        if (startId == endId) return listOfNotNull(findStationById(startId))

        val queue: Queue<List<String>> = LinkedList()
        queue.add(listOf(startId))
        val visited = mutableSetOf(startId)

        while (queue.isNotEmpty()) {
            val path = queue.poll() ?: continue
            val lastId = path.last()

            if (lastId == endId) {
                return path.mapNotNull { findStationById(it) }
            }

            MetroNetwork.connections[lastId]?.forEach { neighbor ->
                if (neighbor !in visited) {
                    visited.add(neighbor)
                    val newPath = path + neighbor
                    queue.add(newPath)
                }
            }
        }

        return null
    }

    private fun findStationById(id: String): Station? {
        return MetroNetwork.stations.find { it.id == id }
    }
}
