package org.example;

public class Book {

    private int id;
    private String title;
    private String author;
    private String genre;
    private int year;
    private int quantity;
    private int available;

    public Book(int id, String title, String author,
                String genre, int year, int quantity, int available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.quantity = quantity;
        this.available = available;
    }

    public Book(String title, String author, String genre,
                int year, int quantity) {
        this(0, title, author, genre, year, quantity, quantity);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getYear() { return year; }
    public int getQuantity() { return quantity; }
    public int getAvailable() { return available; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setYear(int year) { this.year = year; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setAvailable(int available) { this.available = available; }
}
