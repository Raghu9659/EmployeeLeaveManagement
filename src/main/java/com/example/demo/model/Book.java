package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
	
	private int bookId;
	
	@NotBlank(message = "Book name is Required")
	private String bookName;
	
	@NotBlank(message = "Autor name is required")
	private String author;

	
	@Positive(message = "Price must be positive")
	private double price;
	
	private boolean available;
}
