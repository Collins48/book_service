package com.BookService.BookHub.Microservice.Repository

import com.BookService.BookHub.Microservice.Entity.Book
import org.springframework.data.jpa.repository.JpaRepository

interface BookRepository : JpaRepository<Book, Long> {
    fun createBook(book: Book): Book
    fun findByAuthor(author: String): List<Book>
    fun findByTitle(title: String): List<Book>
}