package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ItemFormPanel extends JPanel {

    private static final String[] GENRES = {
            "Fiction", "Non-Fiction", "Science", "History", "Biography",
            "Fantasy", "Mystery", "Romance", "Technology", "Other"
    };

    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;
    private JComboBox<String> genreBox;

    public ItemFormPanel(){
        setLayout(new GridLayout(4, 2, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Book Details"));

        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        genreBox = new JComboBox<String>(GENRES);

        add(new JLabel("Title:"));
        add(titleField);
        add(new JLabel("Author:"));
        add(authorField);
        add(new JLabel("Year:"));
        add(yearField);
        add(new JLabel("Genre:"));
        add(genreBox);
    }
    public String getTitleText(){
        return titleField.getText().trim();
    }
    public String getAuthorText(){
        return authorField.getText().trim();
    }
    public String getYearText(){
        return yearField.getText().trim();
    }
    public String getGenre(){
        return (String) genreBox.getSelectedItem();
    }
    public void showItem(LibraryItem item){
        titleField.setText(item.getTitle());
        yearField.setText(String.valueOf(item.getYear()));
        if (item instanceof Book) {
            Book book = (Book) item;
            authorField.setText(book.getAuthor());
            genreBox.setSelectedItem(book.getGenre());
        } else {
            authorField.setText("");
        }
    }
    public void clearForm(){
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }
}
