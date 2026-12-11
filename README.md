# Personal Library Manager

Name: Yhuri Kyle Ortiz  
Section: CSIT227 - G7

## Description
A Java Swing desktop app for managing a personal book collection.

- View all items in a table (title,author,year,genre,status)
- Add a book using the form (title,author,year,genre)
- Click a row to load it into the form then Update to save changes
- Delete the selected row (asks for confirmation)
- Search by title or author; Show All brings back the full list
- Borrow/Return a book (asks for the borrower's name)
- Double-click a row to see its full details
- Input validation: title and author are required; the year must be a whole number from 1450 to the current year. Errors are shown with a message box, so bad input never crashes the program.

## How to Run
1. Open the `LibraryManager` folder in IntelliJ IDEA (JDK 17 or newer).
2. Open `src/com/library/Main.java`.
3. Click the green Run button beside `main` (or press Shift+F10).

## Project Structure
```
src/com/library/
  Main.java                 entry point
  model/LibraryItem.java    abstract parent class
  model/Borrowable.java     interface
  model/Book.java           subclass, implements Borrowable
  model/Magazine.java       subclass
  service/Library.java      manages the ArrayList<LibraryItem>
  ui/MainFrame.java         main window (JFrame)
  ui/ItemFormPanel.java     add/edit form (JPanel)
```

## Screenshot
![Screenshot](docs/screenshot.png)

## UML Class Diagram
![UML](docs/uml.png)

## Reflection

For me, The hardest part of this project was connecting the GUI to the data without mixing them together at first i thought it just a basic principles of Java and i felt easier to keep a list of books inside the window class but the project required the library class to be the only place where the data is stored.I solved this by showing an ID column in the table so whenever the user selects a row the window also reads the ID and asks the Library for the real object. for the input validation was also tricky because a single letter in the year field would throw a NumberFormatException and will stop the program. I learned to wrap Integer.parseInt  in a try-catch a block and show a friendly JOptionPane message instead.

I also learned  the different layout managers work together that the window uses BorderLayout,the form uses GridLayout and also the buttons and search bar use FlowLayout and putting panels inside other panels made the screen much easier to arrange.

This is the five OOP principles that was also discuss during the lecture and laboratory period that appear in different parts of the code.
- Abstraction: LibraryItem is an abstract class with the common fields (id, title, year) and abstract methods getDetails() and getType().
- Inheritance: Book and Magazine extend LibraryItem and reuse its fields and methods, adding their own (author and genre, or issue number).
- Encapsulation: all fields are private, and the setters reject invalid values, like an empty title or a year outside 1450 to the current year.
- Polymorphism: when a row is double-clicked, the program calls getDetails() through a LibraryItem reference, and Java runs the Book or Magazine version depending on the real object.
- Interface: Book implements Borrowable, so only books can be borrowed and returned.

For the conclusion, this project showed me how planning the classes first makes the GUI part much simpler to build.
