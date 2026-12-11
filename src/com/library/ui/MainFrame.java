package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.Year;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    private static final String[] COLUMNS = {
            "ID", "Type", "Title", "Author", "Year", "Genre", "Status"
    };

    private Library library;
    private ItemFormPanel formPanel;
    private JTextField searchField;
    private JTable table;
    private DefaultTableModel tableModel;

    public MainFrame(){
        library = new Library();
        addSampleData();

        setTitle("Personal Library Manager");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(createTopPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        refreshTable(library.getAll());
    }
    private JPanel createTopPanel(){
        formPanel = new ItemFormPanel();
        searchField = new JTextField(25);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search title or author:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        searchButton.addActionListener(e -> searchItems());
        searchField.addActionListener(e -> searchItems());
        showAllButton.addActionListener(e -> showAll());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        return topPanel;
    }
    private JScrollPane createTablePanel(){
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {
                    fillForm();
                } else if (e.getClickCount() == 2) {
                    showDetails();
                }
            }
        });
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        return scrollPane;
    }
    private JPanel createButtonPanel(){
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton clearButton = new JButton("Clear Form");

        addButton.addActionListener(e -> addBook());
        updateButton.addActionListener(e -> updateItem());
        deleteButton.addActionListener(e -> deleteItem());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());
        clearButton.addActionListener(e -> clearForm());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(clearButton);
        return buttonPanel;
    }

    private void refreshTable(ArrayList<LibraryItem> items){
        tableModel.setRowCount(0);
        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            String author = "-";
            String genre = "-";
            String status = "Library use only";

            if (item instanceof Book) {
                Book book = (Book) item;
                author = book.getAuthor();
                genre = book.getGenre();
            }
            if (item instanceof Magazine) {
                Magazine magazine = (Magazine) item;
                genre = "Issue " + magazine.getIssueNumber();
            }
            if (item instanceof Borrowable) {
                Borrowable borrowable = (Borrowable) item;
                if (borrowable.isBorrowed()) {
                    status = "Borrowed";
                } else {
                    status = "Available";
                }
            }
            Object[] row = {item.getId(), item.getType(), item.getTitle(),
                    author, item.getYear(), genre, status};
            tableModel.addRow(row);
        }
    }
    private void reloadTable(){
        refreshTable(library.search(searchField.getText()));
    }
    private LibraryItem getSelectedItem(){
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int id = (Integer) tableModel.getValueAt(row, 0);
        return library.findById(id);
    }

    private void showError(String message){
        JOptionPane.showMessageDialog(this, message, "Invalid Input", JOptionPane.ERROR_MESSAGE);
    }
    private boolean checkForm(boolean needAuthor){
        if (formPanel.getTitleText().isEmpty()) {
            showError("Title cannot be empty.");
            return false;
        }
        if (needAuthor && formPanel.getAuthorText().isEmpty()) {
            showError("Author cannot be empty.");
            return false;
        }
        try {
            int year = Integer.parseInt(formPanel.getYearText());
            int currentYear = Year.now().getValue();
            if (year < LibraryItem.MIN_YEAR || year > currentYear) {
                showError("Year must be between " + LibraryItem.MIN_YEAR + " and " + currentYear + ".");
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Year must be a whole number (example: 2015).");
            return false;
        }
        return true;
    }

    private void addBook(){
        if (!checkForm(true)) {
            return;
        }
        int year = Integer.parseInt(formPanel.getYearText());
        Book book = new Book(library.generateId(), formPanel.getTitleText(),
                formPanel.getAuthorText(), year, formPanel.getGenre());
        library.add(book);
        reloadTable();
        clearForm();
        JOptionPane.showMessageDialog(this, "Book added successfully.");
    }
    private void updateItem(){
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!checkForm(item instanceof Book)) {
            return;
        }
        int year = Integer.parseInt(formPanel.getYearText());
        library.update(item.getId(), formPanel.getTitleText(),
                formPanel.getAuthorText(), year, formPanel.getGenre());
        reloadTable();
        clearForm();
        JOptionPane.showMessageDialog(this, "Item updated successfully.");
    }
    private void deleteItem(){
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete \"" + item.getTitle() + "\"?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            library.remove(item.getId());
            reloadTable();
            clearForm();
        }
    }
    private void borrowItem(){
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!(item instanceof Borrowable)) {
            JOptionPane.showMessageDialog(this, "Magazines cannot be borrowed.");
            return;
        }
        Borrowable borrowable = (Borrowable) item;
        if (borrowable.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is already borrowed.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Enter the borrower's name:");
        if (name == null) {
            return;
        }
        if (name.trim().isEmpty()) {
            showError("Borrower name cannot be empty.");
            return;
        }
        borrowable.borrow(name);
        reloadTable();
        JOptionPane.showMessageDialog(this, "\"" + item.getTitle() + "\" was borrowed by " + name.trim() + ".");
    }
    private void returnItem(){
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!(item instanceof Borrowable)) {
            JOptionPane.showMessageDialog(this, "Magazines cannot be borrowed or returned.");
            return;
        }
        Borrowable borrowable = (Borrowable) item;
        if (!borrowable.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is not borrowed.");
            return;
        }
        borrowable.returnItem();
        reloadTable();
        JOptionPane.showMessageDialog(this, "\"" + item.getTitle() + "\" was returned.");
    }

    private void searchItems(){
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please type a title or author to search.");
            return;
        }
        ArrayList<LibraryItem> results = library.search(keyword);
        refreshTable(results);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No items found for \"" + keyword + "\".");
        }
    }
    private void showAll(){
        searchField.setText("");
        refreshTable(library.getAll());
    }
    private void showDetails(){
        LibraryItem item = getSelectedItem();
        if (item != null) {
            JOptionPane.showMessageDialog(this, item.getDetails(),
                    "Item Details", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    private void fillForm(){
        LibraryItem item = getSelectedItem();
        if (item != null) {
            formPanel.showItem(item);
        }
    }
    private void clearForm(){
        formPanel.clearForm();
        table.clearSelection();
    }
    private void addSampleData(){
        library.add(new Book(library.generateId(), "Noli Me Tangere", "Jose Rizal", 1887, "Fiction"));
        library.add(new Book(library.generateId(), "El Filibusterismo", "Jose Rizal", 1891, "Fiction"));
        library.add(new Book(library.generateId(), "Clean Code", "Robert C. Martin", 2008, "Technology"));
        library.add(new Magazine(library.generateId(), "National Geographic", 2023, 145));
    }
}
