package org.example.bookservice.controller;

import org.example.bookservice.model.Book;
import org.example.bookservice.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("query", "");
        return "index";
    }

    @PostMapping("/search")
    public String search(@RequestParam(value = "query", required = false) String query,
                         @RequestParam(value = "action", required = false) String action,
                         Model model) {

        List<Book> books;
        if ("showAll".equals(action)) {
            books = bookService.findAll();
            model.addAttribute("message", "Showing all books");
        } else {
            books = bookService.searchByTitleOrAuthor(query);
            if (books.isEmpty()) {
                model.addAttribute("message", "No books found for: " + (query == null ? "" : query));
            } else {
                model.addAttribute("message", "Search results for: " + (query == null ? "" : query));
            }
        }
        model.addAttribute("books", books);
        model.addAttribute("query", query);
        return "index";
    }

    // ----- Add new book form -----
    @GetMapping("/books/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/add";
    }

    @PostMapping("/books")
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "books/add";
        }
        bookService.save(book);
        return "redirect:/?created";
    }

    // ----- Edit form -----
    @GetMapping("/books/{id}/edit")
    public String editForm(@PathVariable("id") UUID id, Model model) {
        return bookService.findById(id)
                .map(b -> {
                    model.addAttribute("book", b);
                    return "books/edit";
                })
                .orElse("redirect:/?notfound");
    }

    @PostMapping("/books/{id}")
    public String updateBook(@PathVariable("id") UUID id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "books/edit";
        }
        // ensure id is set (form may not set it)
        book.setId(id);
        bookService.save(book);
        return "redirect:/?updated";
    }

    // ----- Delete (confirmation page) -----
    @GetMapping("/books/{id}/delete")
    public String confirmDelete(@PathVariable("id") UUID id, Model model) {
        return bookService.findById(id)
                .map(b -> {
                    model.addAttribute("book", b);
                    return "books/confirm_delete";
                })
                .orElse("redirect:/?notfound");
    }

    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable("id") UUID id) {
        bookService.deleteById(id);
        return "redirect:/?deleted";
    }
}

