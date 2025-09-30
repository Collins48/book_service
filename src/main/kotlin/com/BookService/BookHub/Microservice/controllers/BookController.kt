package com.BookService.BookHub.Microservice.controllers

import com.BookService.BookHub.Microservice.Entity.Book
import com.BookService.BookHub.Microservice.Service.BookService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.CrossOrigin
import java.math.BigDecimal

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = ["http://localhost:3000"])
class BookController(private val bookService: BookService) {

    //create a new book
    @PostMapping
    fun createBook(@RequestBody book: Book): Book {
        return bookService.createBook(book)
    }

    //get all books
    @GetMapping
    fun findAllBooks(): List<Book> {
        return bookService.findAllBooks()}

        //get a book by ID
        @GetMapping("/{id}")
        fun findBookById(@PathVariable id: Long): Book? {
            return bookService.findBookById(id)
        }

        //update a book
        @PutMapping("/{id}")
        fun updateBook(@PathVariable id: Long, @RequestBody book: Book): Book {
            return bookService.updateBook(id, book)
        }

    //delete a book
    @DeleteMapping("/{id}")
    fun deleteBook(@PathVariable id: Long){
        return bookService.deleteBook(id)
    }

    //find by author
    @GetMapping("/author/{author}")
    fun findByAuthor(@PathVariable author: String): List<Book> {
        return bookService.findBookByAuthor(author)
    }

    //find by title
    @GetMapping("/title/{title}")
    fun findByTitle(@PathVariable title: String): List<Book> {
        return bookService.findByTitle(title)
    }

    //find by price range
    @GetMapping("/price-range")
    fun findByPriceBetween(
        @RequestParam min: BigDecimal,
        @RequestParam max: BigDecimal
    ): List<Book> {
        return bookService.findByPriceBetween(min, max)
    }

    }


