package com.example.demo.book.dto;

public record BookResponse (
        Long id,
        String title,
        String author,
        String isbn,
        Integer publishYear) {}
