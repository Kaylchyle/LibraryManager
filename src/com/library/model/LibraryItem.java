package com.library.model;

import java.time.Year;
public abstract class LibraryItem {

    public static final int MIN_YEAR = 1450;

    private int id;
    private String title;
    private int year;

    public LibraryItem(int id, String title, int year){
        this.id = id;
        setTitle(title);
        setYear(year);
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title){
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public int getYear(){
        return year;
    }
    public void setYear(int year){
        int currentYear = Year.now().getValue();
        if (year < MIN_YEAR || year > currentYear){
            throw new IllegalArgumentException
                    ("Year must be between " + MIN_YEAR + " and " + currentYear + ".");
        }
        this.year = year;
    }
    public abstract String getDetails();
    public abstract String getType();
    @Override
    public String toString() {
        return getType() + " #" + id + ": " + title + " (" + year + ")";
    }
}
