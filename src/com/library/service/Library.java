package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryItem> items;
    private int nextId;

    public Library(){
        items = new ArrayList<LibraryItem>();
        nextId = 1;
    }
    public int generateId(){
        int id = nextId;
        nextId++;
        return id;
    }
    public void add(LibraryItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public boolean remove(int id) {
        LibraryItem item = findById(id);
        if (item == null) {
            return false;
        }
        items.remove(item);
        return true;
    }
    public boolean update(int id, String title, String author, int year, String genre){
        LibraryItem item = findById(id);
        if (item == null) {
            return false;
        }
        item.setTitle(title);
        item.setYear(year);
        if (item instanceof Book) {
            Book book = (Book) item;
            book.setAuthor(author);
            book.setGenre(genre);
        }
        return true;
    }

    public LibraryItem findById(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                return items.get(i);
            }
        }
        return null;
    }
    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<LibraryItem>(items);
    }
    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<LibraryItem>();
        if (keyword == null) {
            keyword = "";
        }
        String key = keyword.trim().toLowerCase();
        for (int i = 0; i < items.size();i++){
            LibraryItem item = items.get(i);
            boolean match = item.getTitle().toLowerCase().contains(key);

            if (!match && item instanceof Book) {
                Book book = (Book) item;
                match = book.getAuthor().toLowerCase().contains(key);
            }
            if (match) {
                results.add(item);
            }
        }
        return results;
    }
}
