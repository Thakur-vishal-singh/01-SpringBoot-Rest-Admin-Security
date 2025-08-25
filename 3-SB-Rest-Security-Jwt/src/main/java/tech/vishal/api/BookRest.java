package tech.vishal.api;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import tech.vishal.entity.Book;
import tech.vishal.service.BookService;

@Tag(name = "Book Rest API", description = "This is the book api for all endPoint")
@RestController   // this is the Controller with ResponseBody 
@RequestMapping(value="/book/api")
@CrossOrigin
public class BookRest {

	@Autowired
	BookService bookService;
	
//	@Opr
	@GetMapping( value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Book> getBookById(@PathVariable Integer id){
		return ResponseEntity.status(HttpStatus.OK).body(bookService.fetchBookId(id));
	}
	
	
	@GetMapping(value="allBook", produces = MediaType.APPLICATION_JSON_VALUE)
		public ResponseEntity<List<Book>>getAllBook(){
			return ResponseEntity.status(HttpStatus.OK).body(bookService.fetchAllBook());
	}
	
	@PostMapping(value="/saveBook", consumes = MediaType.APPLICATION_JSON_VALUE, produces= MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Book> saveBook(@RequestBody Book book){
		return ResponseEntity.status(HttpStatus.CREATED).body(bookService.saveBook(book));
	}
	
	@DeleteMapping(value="/delete/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
		Boolean deleteBookById = bookService.deleteBookById(id);
		return ResponseEntity.status(HttpStatus.OK).body("success fully delete the book id ::::: "+id+"    "+deleteBookById);
		
	}
	
	
	
	
}
