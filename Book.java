package library;

public class Book {
    private static int totalBooks = 0;

    private String title;
    private int pages;
    private boolean borrowed;

    public Book() {
        this.title = "Unknown";
        this.pages = 100;
        this.borrowed = false;
        totalBooks++;
    }

    public Book(String title, int pages, boolean borrowed) {
        this.title = title;
        this.pages = pages;
        this.borrowed = borrowed;
        totalBooks++;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Pages must be positive!");
        }
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    // Возвращает значение на основе полей
    public String getInfo() {
        String status = borrowed ? "Borrowed" : "Available";
        return title + " (" + pages + " pages) - " + status;
    }

    // Меняет состояние объекта
    public void borrowBook() {
        if (!borrowed) {
            borrowed = true;
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }
}