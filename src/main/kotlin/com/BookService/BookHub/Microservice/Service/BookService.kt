package com.BookService.BookHub.Microservice.Service

import com.BookService.BookHub.Microservice.Entity.Book
import com.BookService.BookHub.Microservice.Repository.BookRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.math.BigDecimal

@Service
class BookService(private val bookRepository: BookRepository) {
    fun createBook(book: Book): Book {

        if(book.title.isBlank()){
            throw IllegalArgumentException("Book title cannot be empty")
        }

        return bookRepository.save(book)
    }

    fun  findAllBooks(): List<Book>{
        return bookRepository.findAll()
    }


    fun findBookById(id: Long): Book? {
        return bookRepository.findByIdOrNull(id)
    }



    fun updateBook(id: Long, updatedBook: Book): Book {
        val existingBook = bookRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Book with id=$id not found") }


        existingBook.title = updatedBook.title
        existingBook.author = updatedBook.author
        existingBook.price = updatedBook.price

        return bookRepository.save(existingBook)


    }

    fun deleteBook(id: Long) {
        val existingBook = bookRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Book with id=$id not found") }

        bookRepository.delete(existingBook)
    }

    fun findBookByAuthor(author: String): List<Book>{
        return bookRepository.findByAuthor(author)
    }

    fun findByPriceBetween(min: BigDecimal, max: BigDecimal): List<Book> {
        return bookRepository.findByPriceBetween(min, max)
    }

    fun findByTitle(title: String): List<Book>{
        return bookRepository.findByTitle(title)
    }

}