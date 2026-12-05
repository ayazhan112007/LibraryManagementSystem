package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAO implements BookRepository {

    private Connection connect() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    // BOOKS: Барлық кітаптарды оқу
    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books ORDER BY id";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getInt("year"),
                        rs.getInt("quantity"),
                        rs.getInt("available")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    // Кітап қосу
    public boolean addBook(Book book) {
        String sql = """
                INSERT INTO books(title, author, genre, year, quantity, available)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre());
            ps.setInt(4, book.getYear());
            ps.setInt(5, book.getQuantity());
            ps.setInt(6, book.getQuantity());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Кітапты өзгерту
    public boolean updateBook(Book book) {
        String sql = """
                UPDATE books
                SET title=?, author=?, genre=?, year=?, quantity=?,
                    available = available + (? - quantity)
                WHERE id=?
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre());
            ps.setInt(4, book.getYear());
            ps.setInt(5, book.getQuantity());
            ps.setInt(6, book.getQuantity());
            ps.setInt(7, book.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Кітапты жою
    public boolean deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id=?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READERS: Барлық оқырмандарды оқу
    public List<Reader> getReaders() {
        List<Reader> readers = new ArrayList<>();

        String sql = "SELECT * FROM readers ORDER BY id";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                readers.add(new Reader(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return readers;
    }

    // Оқырман қосу
    public boolean addReader(Reader reader) {
        String sql = """
                INSERT INTO readers(full_name, phone, email)
                VALUES (?, ?, ?)
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reader.getFullName());
            ps.setString(2, reader.getPhone());
            ps.setString(3, reader.getEmail());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Оқырманды өзгерту
    public boolean updateReader(Reader reader) {
        String sql = """
                UPDATE readers
                SET full_name=?, phone=?, email=?
                WHERE id=?
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reader.getFullName());
            ps.setString(2, reader.getPhone());
            ps.setString(3, reader.getEmail());
            ps.setInt(4, reader.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Оқырманды жою
    public boolean deleteReader(int id) {
        String sql = "DELETE FROM readers WHERE id=?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // LOANS: Берілген кітаптар тізімі
    public List<Loan> getLoans() {
        List<Loan> loans = new ArrayList<>();

        String sql = """
                SELECT l.id, b.title, r.full_name, l.loan_date, l.return_date, l.status
                FROM loans l
                JOIN books b ON b.id = l.book_id
                JOIN readers r ON r.id = l.reader_id
                ORDER BY l.id DESC
                """;

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                loans.add(new Loan(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("full_name"),
                        String.valueOf(rs.getDate("loan_date")),
                        rs.getDate("return_date") == null ? "—" : String.valueOf(rs.getDate("return_date")),
                        rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loans;
    }

    // Кітапты оқырманға беру
    public boolean borrowBook(int bookId, int readerId) {
        String sql = """
                INSERT INTO loans(book_id, reader_id)
                SELECT ?, ?
                WHERE EXISTS (
                    SELECT 1 FROM books WHERE id=? AND available > 0
                )
                """;

        try (Connection con = connect()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, bookId);
                ps.setInt(2, readerId);
                ps.setInt(3, bookId);

                if (ps.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }
            }

            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE books SET available=available-1 WHERE id=?")) {
                ps.setInt(1, bookId);
                ps.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Кітапты қайтару
    public boolean returnBook(int loanId) {
        String sql = """
                UPDATE loans
                SET status='Қайтарылды', return_date=CURRENT_DATE
                WHERE id=? AND status='Берілді'
                RETURNING book_id
                """;

        try (Connection con = connect()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, loanId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        return false;
                    }

                    int bookId = rs.getInt("book_id");

                    try (PreparedStatement update = con.prepareStatement(
                            "UPDATE books SET available=available+1 WHERE id=?")) {
                        update.setInt(1, bookId);
                        update.executeUpdate();
                    }
                }
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}