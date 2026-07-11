package com.synflow.core
import org.kohsuke.github.GitHubBuilder
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class TestGithubRepo(
    @Value("\${platform.github.token}") private val token: String
) : CommandLineRunner {

    // Let IntelliJ generate this exact line using Cmd+I / Ctrl+I
    override fun run(vararg args: String) {
        val git = GitHubBuilder().withOAuthToken(token).build()
        val me = git.myself

        println("My Username is: ${me.login}")
        println("My Public Repositories: ${me.publicRepoCount}")
    }
}