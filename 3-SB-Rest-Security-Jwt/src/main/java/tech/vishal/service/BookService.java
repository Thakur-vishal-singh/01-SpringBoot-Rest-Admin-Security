package tech.vishal.service;


import java.util.List;

import tech.vishal.entity.Book;

public interface BookService {

	
	Book saveBook(Book saveNewBook);
	
	Book fetchBookId(Integer id);
	
	List<Book> fetchAllBook();
	
	Boolean deleteBookById(Integer id);
	
	
}
