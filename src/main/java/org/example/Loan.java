package org.example;

public class Loan {

    private int id;
    private String bookTitle;
    private String readerName;
    private String loanDate;
    private String returnDate;
    private String status;

    public Loan(int id, String bookTitle, String readerName,
                String loanDate, String returnDate, String status) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.readerName = readerName;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getId() { return id; }
    public String getBookTitle() { return bookTitle; }
    public String getReaderName() { return readerName; }
    public String getLoanDate() { return loanDate; }
    public String getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
}
