package org.example;

import java.util.*;

public class LibraryService {

    private final BookRepository dao;

    private List<Book> books = new ArrayList<>();
    private Map<Integer, Book> bookMap = new HashMap<>();
    private Set<String> authors = new HashSet<>();

    public LibraryService(BookRepository dao) {
        this.dao = dao;
    }

    // Thread арқылы кітаптарды фондық жүктеу
    public void loadBooksInBackground(Runnable onComplete) {
        Thread thread = new Thread(() -> {
            books = dao.getBooks();

            bookMap.clear();
            authors.clear();

            for (Book book : books) {
                bookMap.put(book.getId(), book);
                authors.add(book.getAuthor());
            }

            onComplete.run();
        });

        thread.start();
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public Map<Integer, Book> getBookMap() {
        return new HashMap<>(bookMap);
    }

    public Set<String> getAuthors() {
        return new HashSet<>(authors);
    }

    public void refreshBooks() {
        books = dao.getBooks();

        bookMap.clear();
        authors.clear();

        for (Book book : books) {
            bookMap.put(book.getId(), book);
            authors.add(book.getAuthor());
        }
    }

    // Map арқылы ID бойынша кітапты табу
    public Book findBook(int id) {
        return bookMap.get(id);
    }

    // Set-те авторлар қайталанбайды, сондықтан өлшемі = авторлар саны
    public int getAuthorCount() {
        return authors.size();
    }

    public List<Book> searchBooks(String keyword) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || book.getAuthor().toLowerCase().contains(keyword.toLowerCase())
                    || book.getGenre().toLowerCase().contains(keyword.toLowerCase())
                    || String.valueOf(book.getYear()).contains(keyword)) {
                result.add(book);
            }
        }

        return result;
    }
}