package com.synflow.domain.ports
import  com.synflow.domain.models.ProjectRequestsEvent

interface ProjectRepository {
    fun saveProject(event : ProjectRequestsEvent)
    fun getProjectByName(repoName : String) : ProjectRequestsEvent?
    fun getAllProjects() : List<ProjectRequestsEvent>


}