package com.synflow.domain.models

import java.util.UUID

data class ProjectRequestsEvent (
    val id : String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val repoName : String,
    val targetLanguage : String,
    val timestamp: Long
)
