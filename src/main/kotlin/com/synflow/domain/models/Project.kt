package com.synflow.domain.models

import java.util.UUID

data class Project(
    val id: String = UUID.randomUUID().toString(),
    val eventId: String,
    val title: String,
    val description: String,
    val repoName: String,
    val targetLanguage: String,
    val githubUrl : String? = null,
    val timestamp: Long,
    val createdAt : Long = System.currentTimeMillis(),
    val updatedAt : Long = System.currentTimeMillis()
)
