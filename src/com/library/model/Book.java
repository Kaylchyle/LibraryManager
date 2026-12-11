package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowerName;

    public Book(int id, String title, String author, int year, String genre){
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.borrowerName = "";
    }
    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }
    public String getGenre(){
        return genre;
    }
    public void setGenre(String genre){
        if (genre == null || genre.trim().isEmpty()){
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre.trim();
    }
    public String getBorrowerName(){
        return borrowerName;
    }

    @Override
    public void borrow(String name){
        if (borrowed){
            throw new IllegalStateException("This book is already borrowed.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        borrowed = true;
        borrowerName = name.trim();
    }
    @Override
    public void returnItem() {
        if (!borrowed) {
            throw new IllegalStateException("This book is not borrowed.");
        }
        borrowed = false;
        borrowerName = "";
    }
    @Override
    public boolean isBorrowed() {
        return borrowed;
    }
    @Override
    public String getDetails() {
        String status;
        if (borrowed) {
            status = "Borrowed by " + borrowerName;
        } else {
            status = "Available";
        }
        return "BOOK\n"
                + "ID: " + getId() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Author: " + author + "\n"
                + "Year: " + getYear() + "\n"
                + "Genre: " + genre + "\n"
                + "Status: " + status;
    }
    @Override
    public String getType() {
        return "Book";
    }
    @Override
    public String toString() {
        return super.toString() + " by " + author;
    }
}
