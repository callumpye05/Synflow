package com.synflow.core

import com.synflow.domain.models.ProjectRequestsEvent
import com.synflow.domain.ports.ProjectRepositoryProvider
import org.springframework.stereotype.Component

@Component
class ProjectOrchestrator( private val repoProvider : ProjectRepositoryProvider){

    fun saveProject(evt: ProjectRequestsEvent) {
        println("Event packet received")

        println("Starting process for: ${evt.repoName}...")
        repoProvider.createRepo(evt.repoName)

        println("Domain assets successfully coordinated.")
    }

}