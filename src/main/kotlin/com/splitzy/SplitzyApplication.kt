package com.splitzy

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SplitzyApplication

fun main(args: Array<String>) {
	runApplication<SplitzyApplication>(*args)
}
