package org.example;

import java.util.List;

// LibraryService нақты DAO класына емес, осы интерфейске тәуелді (SOLID - D)
public interface BookRepository {
    List<Book> getBooks();
}
