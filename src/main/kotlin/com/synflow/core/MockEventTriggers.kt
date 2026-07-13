package com.synflow.core
import com.synflow.domain.models.ProjectRequestsEvent
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class MockEventTriggers(
    private val orchestrator : ProjectOrchestrator
) : CommandLineRunner {


    override fun run(vararg args: String) {
        val fakeEvent = ProjectRequestsEvent(title = "test2" , description = "test" , repoName = "test3" , targetLanguage = "java")
        println("Handing event down to Orchestrator")

        try {
            orchestrator.saveProject(fakeEvent)
            println("Orchestration sequence completed")
        } catch (e: Exception) {
            println("CRITICAL FAILURE in pipeline with : ${e.message}")
            e.printStackTrace()
        }
    }
}