package com.synflow.infrastructure

import com.synflow.domain.ports.ProjectRepositoryProvider
import org.kohsuke.github.GitHubBuilder
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class GithubRepoCreator(@Value("\${platform.github.token}") private val token: String,) : ProjectRepositoryProvider {

    override fun createRepo(repoName: String) {
        println("GithubRepoCreator triggered")
        val git = GitHubBuilder().withOAuthToken(token).build()

        println("firing live API request to GitHub to create repository with name: '$repoName'")
        git.createRepository(repoName).create()

        println("GitHub confirmed repository creation")
    }
}

