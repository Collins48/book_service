package com.BookService.BookHub.Microservice.Repository

import com.BookService.BookHub.Microservice.Entity.Book
import org.springframework.data.jpa.repository.JpaRepository
import java.math.BigDecimal

interface BookRepository : JpaRepository<Book, Long> {
    fun findByAuthor(author: String): List<Book>
    fun findByTitle(title: String): List<Book>
    fun findByPriceBetween(minPrice: BigDecimal, maxPrice: BigDecimal): List<Book>

}