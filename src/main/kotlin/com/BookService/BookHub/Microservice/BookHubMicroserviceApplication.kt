package com.BookService.BookHub.Microservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BookHubMicroserviceApplication

fun main(args: Array<String>) {
	runApplication<BookHubMicroserviceApplication>(*args)
}
