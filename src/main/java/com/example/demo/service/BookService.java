package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Book;

@Service
public class BookService {
	
	List<Book> books = new ArrayList<>() ;
	
	
	//Add Book
	public String addBook(Book book) {
		books.add(book);
		return "Book added Successfully";
	}
	
	//Get All Books
	public List<Book> getAllBooks(){
		return books;
	}
	
	//Search book By Id
	
	public Book getBookById( int id) {
		
		for(Book book : books) {
			if(book.getBookId() == id) {
				return book;
			}
		}
		return null;
	}
	
	//Update Availability
	public String updateAvailability(int id, boolean available) {
		
		for(Book book : books) {
			
			if(book.getBookId() == id) {
				book.setAvailable(available);
				return "Avalability Updated";
			}
		}
		return "Book not Found";
	}
	
	//Delete Book
	   public String deleteBook(int id) {

	        for (Book book : books) {

	            if (book.getBookId() == id) {

	                books.remove(book);

	                return "Book Deleted";
	            }
	        }

	        return "Book Not Found";
	    }
		
		
	

}
