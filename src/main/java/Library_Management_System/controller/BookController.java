package Library_Management_System.controller;


import Library_Management_System.entity.Book;
import Library_Management_System.service.BookServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private  BookServices bookservices;


    //create a new book
    @PostMapping
    public Book addBook(@RequestBody Book book){
        return bookservices.addBook(book);
    }
    //Get all Books
    @GetMapping
    public List<Book> getAllBooks(){
        return bookservices.getAllBooks();
    }

    //get by id
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id){
        return bookservices.getBookById(id);
    }

    //update book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book){
        return bookservices.updateBook(id, book);
    }

    //delete Book

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id){
        bookservices.deleteBook(id);
        return "Book deleted with id: " + id;
    }

}
