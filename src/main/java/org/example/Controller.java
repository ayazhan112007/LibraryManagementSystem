package org.example;

public class Controller {

    private final DAO dao;
    private final LibraryService service;

    public Controller() {
        dao = new DAO();
        service = new LibraryService(dao);
    }

    public DAO getDAO() {
        return dao;
    }

    public LibraryService getService() {
        return service;
    }

    public boolean addBook(Book book) {
        boolean result = dao.addBook(book);
        if (result) service.refreshBooks();
        return result;
    }

    public boolean updateBook(Book book) {
        boolean result = dao.updateBook(book);
        if (result) service.refreshBooks();
        return result;
    }

    public boolean deleteBook(int id) {
        boolean result = dao.deleteBook(id);
        if (result) service.refreshBooks();
        return result;
    }

    public boolean addReader(Reader reader) {
        return dao.addReader(reader);
    }

    public boolean updateReader(Reader reader) {
        return dao.updateReader(reader);
    }

    public boolean deleteReader(int id) {
        return dao.deleteReader(id);
    }

    public boolean borrowBook(int bookId, int readerId) {
        boolean result = dao.borrowBook(bookId, readerId);
        if (result) service.refreshBooks();
        return result;
    }

    public java.util.List<Loan> getLoans() {
        return dao.getLoans();
    }

    public boolean returnBook(int loanId) {
        boolean result = dao.returnBook(loanId);
        if (result) service.refreshBooks();
        return result;
    }
}