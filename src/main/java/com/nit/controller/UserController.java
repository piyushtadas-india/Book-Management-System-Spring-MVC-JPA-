package com.nit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nit.entity.Book;
import com.nit.repository.BookRepository;

@Controller
public class UserController {
	
	@Autowired
	BookRepository bookRepository;

	@GetMapping("/book")
	public String getBookFrom() {
		return "book";
	}

	@GetMapping("/search")
	public String searchBook(@RequestParam int id, Model model) {

		System.err.println("method called" + id);
         
	Optional<Book> op =	bookRepository.findById(id);
	if(op.isPresent())
	{
		Book book=op.get();
		model.addAttribute("book",book);
	}
	else {
		model.addAttribute("msg","Book not available");
	}
		return "book";
	}

}