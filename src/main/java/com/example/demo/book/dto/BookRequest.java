package com.example.demo.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest (
        @NotBlank String title,
        @NotBlank String author,
        @NotBlank String isbn,
        @NotNull Integer publishYear) {}
