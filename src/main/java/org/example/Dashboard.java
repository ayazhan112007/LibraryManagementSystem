package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Dashboard extends JFrame {

    private final Controller controller;

    private JTable bookTable;
    private JTable readerTable;
    private JTable loanTable;

    private DefaultTableModel bookModel;
    private DefaultTableModel readerModel;
    private DefaultTableModel loanModel;

    private JTextField titleField;
    private JTextField authorField;
    private JTextField genreField;
    private JTextField yearField;
    private JTextField quantityField;
    private JTextField searchField;
    private JLabel statsLabel;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;

    public Dashboard(Controller controller) {
        this.controller = controller;

        setTitle("Library Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(AppStyle.BACKGROUND);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Кітаптар", createBooksPanel());
        tabs.addTab("Оқырмандар", createReadersPanel());
        tabs.addTab("Кітап беру / қайтару", createLoanPanel());

        add(tabs);

        loadBooks();
        loadReaders();
        loadLoans();
    }

    // КІТАПТАР БӨЛІМІ
    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("КІТАПХАНА КІТАПТАРЫ");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(AppStyle.DARK_BLUE);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(Color.WHITE);
        top.add(title);

        statsLabel = new JLabel();
        AppStyle.styleLabel(statsLabel);
        top.add(Box.createHorizontalStrut(30));
        top.add(statsLabel);

        panel.add(top, BorderLayout.NORTH);

        String[] columns = {"ID", "Атауы", "Автор", "Жанр", "Жылы", "Саны", "Қолжетімді"};

        bookModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable = new JTable(bookModel);
        AppStyle.styleTable(bookTable);

        panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBackground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(2, 5, 8, 8));
        form.setBackground(Color.WHITE);

        titleField = new JTextField();
        authorField = new JTextField();
        genreField = new JTextField();
        yearField = new JTextField();
        quantityField = new JTextField();

        addField(form, "Кітап атауы", titleField);
        addField(form, "Автор", authorField);
        addField(form, "Жанр", genreField);
        addField(form, "Жылы", yearField);
        addField(form, "Саны", quantityField);

        bottom.add(form, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.setBackground(Color.WHITE);

        JButton add = new JButton("Қосу");
        JButton edit = new JButton("Өзгерту");
        JButton delete = new JButton("Жою");
        JButton search = new JButton("Іздеу");
        JButton refresh = new JButton("Жаңарту");

        searchField = new JTextField(12);

        for (JButton button : new JButton[]{add, edit, delete, search, refresh}) {
            AppStyle.styleButton(button);
        }

        buttons.add(add);
        buttons.add(edit);
        buttons.add(delete);
        buttons.add(new JLabel("Іздеу:"));
        buttons.add(searchField);
        buttons.add(search);
        buttons.add(refresh);

        bottom.add(buttons, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.SOUTH);

        add.addActionListener(e -> addBook());
        edit.addActionListener(e -> editBook());
        delete.addActionListener(e -> deleteBook());
        search.addActionListener(e -> searchBooks());
        refresh.addActionListener(e -> loadBooks());

        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && bookTable.getSelectedRow() >= 0) {
                int row = bookTable.getSelectedRow();

                titleField.setText(bookModel.getValueAt(row, 1).toString());
                authorField.setText(bookModel.getValueAt(row, 2).toString());
                genreField.setText(bookModel.getValueAt(row, 3).toString());
                yearField.setText(bookModel.getValueAt(row, 4).toString());
                quantityField.setText(bookModel.getValueAt(row, 5).toString());
            }
        });

        return panel;
    }

    // ОҚЫРМАНДАР БӨЛІМІ
    private JPanel createReadersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("ОҚЫРМАНДАР");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(AppStyle.DARK_BLUE);
        panel.add(title, BorderLayout.NORTH);

        String[] columns = {"ID", "Аты-жөні", "Телефон", "Email"};

        readerModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        readerTable = new JTable(readerModel);
        AppStyle.styleTable(readerTable);

        panel.add(new JScrollPane(readerTable), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBackground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(1, 3, 8, 8));
        form.setBackground(Color.WHITE);

        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();

        addField(form, "Аты-жөні", nameField);
        addField(form, "Телефон", phoneField);
        addField(form, "Email", emailField);

        bottom.add(form, BorderLayout.NORTH);

        JPanel buttons = new JPanel();
        buttons.setBackground(Color.WHITE);

        JButton add = new JButton("Қосу");
        JButton edit = new JButton("Өзгерту");
        JButton delete = new JButton("Жою");
        JButton refresh = new JButton("Жаңарту");

        for (JButton b : new JButton[]{add, edit, delete, refresh}) {
            AppStyle.styleButton(b);
            buttons.add(b);
        }

        bottom.add(buttons, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.SOUTH);

        add.addActionListener(e -> addReader());
        edit.addActionListener(e -> editReader());
        delete.addActionListener(e -> deleteReader());
        refresh.addActionListener(e -> loadReaders());

        readerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && readerTable.getSelectedRow() >= 0) {
                int row = readerTable.getSelectedRow();

                nameField.setText(readerModel.getValueAt(row, 1).toString());
                phoneField.setText(readerModel.getValueAt(row, 2).toString());
                emailField.setText(readerModel.getValueAt(row, 3).toString());
            }
        });

        return panel;
    }

    // КІТАП БЕРУ ЖӘНЕ ҚАЙТАРУ
    private JPanel createLoanPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("КІТАП БЕРУ ЖӘНЕ ҚАЙТАРУ");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(AppStyle.DARK_BLUE);

        JButton borrow = new JButton("Кітапты оқырманға беру");
        JButton returned = new JButton("Кітапты қайтару");

        AppStyle.styleButton(borrow);
        AppStyle.styleButton(returned);

        borrow.addActionListener(e -> {
            String bookId = JOptionPane.showInputDialog(this, "Кітап ID енгіз:");
            if (bookId == null) return;

            String readerId = JOptionPane.showInputDialog(this, "Оқырман ID енгіз:");
            if (readerId == null) return;

            try {
                Book book = controller.getService().findBook(Integer.parseInt(bookId));
                if (book == null) {
                    showError("Мұндай ID-мен кітап жоқ!");
                    return;
                }
                if (book.getAvailable() == 0) {
                    showError("Бұл кітаптың қолжетімді данасы жоқ!");
                    return;
                }

                boolean result = controller.borrowBook(
                        Integer.parseInt(bookId),
                        Integer.parseInt(readerId)
                );

                showResult(result, "Кітап берілді", "Кітап берілмеді");
                loadBooks();
                loadLoans();

            } catch (NumberFormatException ex) {
                showError("ID сан болуы керек!");
            }
        });

        returned.addActionListener(e -> {
            String loanId;
            int row = loanTable.getSelectedRow();

            // кестеден жол таңдалса, соның ID-ін аламыз
            if (row >= 0) {
                loanId = loanModel.getValueAt(row, 0).toString();
            } else {
                loanId = JOptionPane.showInputDialog(this, "Берілген кітаптың Loan ID енгіз:");
            }

            if (loanId == null) return;

            try {
                boolean result = controller.returnBook(Integer.parseInt(loanId));

                showResult(result, "Кітап қайтарылды", "Қайтару орындалмады");
                loadBooks();
                loadLoans();

            } catch (NumberFormatException ex) {
                showError("ID сан болуы керек!");
            }
        });

        JButton refresh = new JButton("Жаңарту");
        AppStyle.styleButton(refresh);
        refresh.addActionListener(e -> loadLoans());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        top.setBackground(Color.WHITE);
        top.add(title);
        top.add(Box.createHorizontalStrut(20));
        top.add(borrow);
        top.add(returned);
        top.add(refresh);
        panel.add(top, BorderLayout.NORTH);

        // берілген кітаптар кестесі
        String[] columns = {"Loan ID", "Кітап", "Оқырман", "Берілген күні", "Қайтарылған күні", "Мәртебе"};

        loanModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        loanTable = new JTable(loanModel);
        AppStyle.styleTable(loanTable);
        panel.add(new JScrollPane(loanTable), BorderLayout.CENTER);

        return panel;
    }

    // БЕРІЛГЕН КІТАПТАРДЫ ЖҮКТЕУ
    private void loadLoans() {
        loanModel.setRowCount(0);

        for (Loan loan : controller.getLoans()) {
            loanModel.addRow(new Object[]{
                    loan.getId(),
                    loan.getBookTitle(),
                    loan.getReaderName(),
                    loan.getLoanDate(),
                    loan.getReturnDate(),
                    loan.getStatus()
            });
        }
    }

    // КІТАП ҚОСУ
    private void addBook() {
        try {
            if (titleField.getText().isBlank()
                    || authorField.getText().isBlank()) {
                showError("Кітап атауы мен авторын енгіз!");
                return;
            }

            Book book = new Book(
                    titleField.getText().trim(),
                    authorField.getText().trim(),
                    genreField.getText().trim(),
                    Integer.parseInt(yearField.getText()),
                    Integer.parseInt(quantityField.getText())
            );

            if (book.getQuantity() < 1) {
                showError("Кітап саны кемінде 1 болуы керек!");
                return;
            }

            showResult(controller.addBook(book),
                    "Кітап қосылды!", "Кітап қосылмады!");

            loadBooks();
            clearBookFields();

        } catch (NumberFormatException e) {
            showError("Жылы мен санына дұрыс сан енгіз!");
        }
    }

    // КІТАП ӨЗГЕРТУ
    private void editBook() {
        int row = bookTable.getSelectedRow();

        if (row < 0) {
            showError("Өзгертетін кітапты таңда!");
            return;
        }

        try {
            int id = Integer.parseInt(bookModel.getValueAt(row, 0).toString());

            Book book = new Book(
                    id,
                    titleField.getText().trim(),
                    authorField.getText().trim(),
                    genreField.getText().trim(),
                    Integer.parseInt(yearField.getText()),
                    Integer.parseInt(quantityField.getText()),
                    Integer.parseInt(bookModel.getValueAt(row, 6).toString())
            );

            showResult(controller.updateBook(book),
                    "Кітап өзгертілді!", "Өзгерту орындалмады!");

            loadBooks();

        } catch (NumberFormatException e) {
            showError("Жылы мен санына дұрыс сан енгіз!");
        }
    }

    // КІТАП ЖОЮ
    private void deleteBook() {
        int row = bookTable.getSelectedRow();

        if (row < 0) {
            showError("Жоятын кітапты таңда!");
            return;
        }

        int id = Integer.parseInt(bookModel.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this, "Кітапты жоюға сенімдісің бе?",
                "Растау", JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            showResult(controller.deleteBook(id),
                    "Кітап жойылды!", "Кітап жойылмады!");

            loadBooks();
            clearBookFields();
        }
    }

    // КІТАП ІЗДЕУ
    private void searchBooks() {
        String keyword = searchField.getText().trim();

        bookModel.setRowCount(0);

        List<Book> result = controller.getService().searchBooks(keyword);

        for (Book b : result) {
            addBookRow(b);
        }
    }

    // ОҚЫРМАН ҚОСУ
    private void addReader() {
        if (nameField.getText().isBlank()) {
            showError("Оқырман атын енгіз!");
            return;
        }

        Reader reader = new Reader(
                nameField.getText().trim(),
                phoneField.getText().trim(),
                emailField.getText().trim()
        );

        showResult(controller.addReader(reader),
                "Оқырман қосылды!", "Оқырман қосылмады!");

        loadReaders();
    }

    // ОҚЫРМАН ӨЗГЕРТУ
    private void editReader() {
        int row = readerTable.getSelectedRow();

        if (row < 0) {
            showError("Өзгертетін оқырманды таңда!");
            return;
        }

        int id = Integer.parseInt(readerModel.getValueAt(row, 0).toString());

        Reader reader = new Reader(
                id,
                nameField.getText().trim(),
                phoneField.getText().trim(),
                emailField.getText().trim()
        );

        showResult(controller.updateReader(reader),
                "Оқырман өзгертілді!", "Өзгерту орындалмады!");

        loadReaders();
    }

    // ОҚЫРМАН ЖОЮ
    private void deleteReader() {
        int row = readerTable.getSelectedRow();

        if (row < 0) {
            showError("Жоятын оқырманды таңда!");
            return;
        }

        int id = Integer.parseInt(readerModel.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this, "Оқырманды жоюға сенімдісің бе?",
                "Растау", JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            showResult(controller.deleteReader(id),
                    "Оқырман жойылды!", "Оқырман жойылмады!");

            loadReaders();
        }
    }

    // КІТАПТАРДЫ ЖҮКТЕУ
    private void loadBooks() {
        controller.getService().loadBooksInBackground(() ->
                SwingUtilities.invokeLater(() -> {
                    bookModel.setRowCount(0);

                    for (Book book : controller.getService().getBooks()) {
                        addBookRow(book);
                    }

                    statsLabel.setText("Кітаптар: " + controller.getService().getBooks().size()
                            + "   Авторлар: " + controller.getService().getAuthorCount());
                })
        );
    }

    private void addBookRow(Book b) {
        bookModel.addRow(new Object[]{
                b.getId(),
                b.getTitle(),
                b.getAuthor(),
                b.getGenre(),
                b.getYear(),
                b.getQuantity(),
                b.getAvailable()
        });
    }

    // ОҚЫРМАНДАРДЫ ЖҮКТЕУ
    private void loadReaders() {
        readerModel.setRowCount(0);

        for (Reader reader : controller.getDAO().getReaders()) {
            readerModel.addRow(new Object[]{
                    reader.getId(),
                    reader.getFullName(),
                    reader.getPhone(),
                    reader.getEmail()
            });
        }
    }

    private void addField(JPanel panel, String name, JTextField field) {
        JPanel item = new JPanel(new BorderLayout(3, 3));
        item.setBackground(Color.WHITE);

        JLabel label = new JLabel(name);
        AppStyle.styleLabel(label);
        AppStyle.styleInput(field);

        item.add(label, BorderLayout.NORTH);
        item.add(field, BorderLayout.CENTER);

        panel.add(item);
    }

    private void clearBookFields() {
        titleField.setText("");
        authorField.setText("");
        genreField.setText("");
        yearField.setText("");
        quantityField.setText("");
    }

    private void showResult(boolean result, String success, String failure) {
        JOptionPane.showMessageDialog(
                this,
                result ? success : failure,
                "Library System",
                result ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE
        );
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this, message, "Қате", JOptionPane.ERROR_MESSAGE
        );
    }
}