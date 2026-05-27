package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
@Validated
public class BookController {
	
	@Autowired
	BookService service;
	
	//Add Book
	@PostMapping
	public String addBook(@Valid @RequestBody Book book) {
		
		return service.addBook(book);
	}
	
	//Get All Book
	@GetMapping
	public List<Book> getAllBooks(){
		return service.getAllBooks();
	}
	
	// Search Book By ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return service.getBookById(id);
    }
	
	//Update Avaliablity
	@PutMapping("/{id}")
	public String updateAvailabilty(@PathVariable int id, @RequestParam boolean available) {
		return service.updateAvailability(id, available);
	}
	
	//Delete Book
	  @DeleteMapping("/{id}")
	    public String deleteBook(@PathVariable int id) {
	        return service.deleteBook(id);
	    }
	

}
