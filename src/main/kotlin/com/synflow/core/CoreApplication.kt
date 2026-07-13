package com.synflow.core

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.synflow"])
class CoreApplication

fun main(args: Array<String>) {
	runApplication<CoreApplication>(*args)
}
