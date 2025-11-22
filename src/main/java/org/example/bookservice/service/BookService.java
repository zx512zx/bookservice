package org.example.bookservice.service;

import org.example.bookservice.model.Book;
import org.example.bookservice.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> searchByTitleOrAuthor(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String q = query.trim();
        List<Book> byTitle = bookRepository.findByTitleContainingIgnoreCase(q);
        List<Book> byAuthor = bookRepository.findByAuthorContainingIgnoreCase(q);

        // merge results without duplicates
        List<Book> result = new ArrayList<>(byTitle);
        for (Book b : byAuthor) {
            if (result.stream().noneMatch(existing -> existing.getId().equals(b.getId()))) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    public Optional<Book> findById(UUID id) {
        return bookRepository.findById(id);
    }

    @Transactional
    public void deleteById(UUID id) {
        bookRepository.deleteById(id);
    }
}

