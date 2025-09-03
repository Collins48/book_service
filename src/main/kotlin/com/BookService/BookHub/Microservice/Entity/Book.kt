package com.BookService.BookHub.Microservice.Entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id

import jakarta.persistence.Table
import java.math.BigDecimal


@Entity
@Table(name = "book")
data class Book(
    @Id
    @GeneratedValue
    val bookId: Long? = null,

    @Column(nullable = false)
    val title: String,
    @Column(nullable = false)
    val author: String,
    @Column(nullable = false)
    val price: BigDecimal,
    val pages: Int,
    val year: Int,

    )
