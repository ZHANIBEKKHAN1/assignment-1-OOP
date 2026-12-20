# Library Management System (Assignment 1 - Java OOP)

A simple Java project demonstrating basic object-oriented programming concepts: classes, objects, constructors, encapsulation, getters/setters, validation, and static members.

## Project Structure

```text
src/
└── library/
    ├── Book.java
    ├── Reader.java
    ├── Library.java
    └── Main.java
```

## Classes Description

### `Book`
Represents a book in the library.
* **Fields:** `title` (`String`), `pages` (`int`), `borrowed` (`boolean`), and a static field `totalBooks` (`int`) that counts created books.
* **Methods:**
  * `getInfo()` — returns a formatted string with book details and status.
  * `borrowBook()` — marks the book as borrowed if it is available.
  * `getTotalBooks()` — static method that returns the total number of created `Book` objects.
* **Validation:** `setPages(int pages)` only accepts positive values.

### `Reader`
Represents a library reader.
* **Fields:** `name` (`String`), `booksCount` (`int`), `fine` (`double`).
* **Methods:**
  * `hasFine()` — returns `true` if the reader has an unpaid fine.
  * `takeBook()` — increases the reader's `booksCount` by 1.
* **Validation:** `setBooksCount` and `setFine` do not accept negative values.

### `Library`
Represents a library branch.
* **Fields:** `name` (`String`), `capacity` (`int`), `open` (`boolean`).
* **Methods:**
  * `getStatus()` — returns the library's name, capacity, and open/closed status.
  * `closeLibrary()` — sets the library status to closed.
* **Validation:** `setCapacity(int capacity)` only accepts positive values.

### `Main`
Client code that demonstrates:
* Creating objects using both no-argument and parameterized constructors.
* Reading user input with `Scanner`.
* Updating object fields using setters and showing state before/after modification.
* Calling non-static methods of all classes.
* Storing `Book` objects in an array and printing them using a loop.
* Calling the static method `Book.getTotalBooks()` via the class name.

## How to Run

1. Open the project in IntelliJ IDEA (or any Java IDE).
2. Run `src/library/Main.java`.
3. Follow the console prompts to enter a book title and number of pages.

Or compile and run from the terminal inside the `src` folder:

```bash
javac library/*.java
java library.Main
```
