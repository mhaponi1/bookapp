package com.bookapp.controller;

import com.bookapp.model.Book;
import com.bookapp.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping("/")
    public String index(@RequestParam(required = false) String search, Model model) {
        List<Book> books;
        if (search != null && !search.isBlank()) {
            books = bookService.search(search);
            model.addAttribute("search", search);
        } else {
            books = bookService.findAll();
        }
        model.addAttribute("books", books);
        return "index";
    }

    @GetMapping("/books/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new RuntimeException("Książka nie znaleziona"));
        model.addAttribute("book", book);
        return "book-detail";
    }

    @GetMapping("/books/new")
    public String newBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @PostMapping("/books")
    public String saveBook(@Valid @ModelAttribute Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "book-form";
        }
        bookService.save(book);
        return "redirect:/";
    }

    @GetMapping("/books/{id}/edit")
    public String editBookForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new RuntimeException("Książka nie znaleziona"));
        model.addAttribute("book", book);
        return "book-form";
    }

    @PostMapping("/books/{id}")
    public String updateBook(@PathVariable Long id, @Valid @ModelAttribute Book book,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "book-form";
        }
        book.setId(id);
        bookService.save(book);
        return "redirect:/books/" + id;
    }

    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/";
    }
}
