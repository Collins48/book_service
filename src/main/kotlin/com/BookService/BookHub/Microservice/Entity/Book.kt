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
    var title: String,
    @Column(nullable = false)
    var author: String,
    @Column(nullable = false)
    var price: BigDecimal,
    val pages: Int,
    var year: Int,

    )
