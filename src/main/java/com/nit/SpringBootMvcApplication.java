package com.nit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.nit.entity.Book;
import com.nit.repository.BookRepository;

@SpringBootApplication
public class SpringBootMvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootMvcApplication.class, args);
	}

//	 @Autowired
//	BookRepository bookRepository;
//	
//	@Override
//	public void run(String... args) throws Exception {
//		
//		Book b = new Book();
//		b.setId(5);
//		b.setName("C++");
//		b.setPrice(5000.d);
//		b.setQty(5);
//		
//		bookRepository.save(b);
//		
//		System.err.println("Data insert");
//		
//		
//	}
	

}