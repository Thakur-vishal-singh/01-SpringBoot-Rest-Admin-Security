package tech.vishal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.vishal.entity.Book;
import tech.vishal.exception.BookAlreadyExistException;
import tech.vishal.exception.BookNotFoundException;
import tech.vishal.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService{

	@Autowired
	BookRepository bookRepo;
	
	@Override
	public Book saveBook(Book saveNewBook) {
		if(bookRepo.existsById(saveNewBook.getId())) {
			throw new BookAlreadyExistException("A book with this id ::::"+saveNewBook.getId()+" Already exist id");
		}
		return bookRepo.save(saveNewBook);
	}

	@Override
	public Book fetchBookId(Integer id) {
		return bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException("Book not Found Exception ::::"+id));
	}

	@Override
	public List<Book> fetchAllBook() {
		if(bookRepo.findAll().isEmpty()) {
			throw new BookNotFoundException("Book Not Found Exception");
		}
		return bookRepo.findAll();
	}

	@Override
	public Boolean deleteBookById(Integer id) {
		boolean existsById = bookRepo.existsById(id);
		if(existsById) {
			bookRepo.deleteById(id);
			return true;
		}
		throw new BookNotFoundException("A book with this id ::::: "+id+" Not exist in the DB");
	}

	
}
