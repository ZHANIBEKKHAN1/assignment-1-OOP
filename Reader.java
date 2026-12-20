package library;

public class Reader {
    private String name;
    private int booksCount;
    private double fine;

    public Reader() {
        this.name = "Guest";
        this.booksCount = 0;
        this.fine = 0.0;
    }

    public Reader(String name, int booksCount, double fine) {
        this.name = name;
        this.booksCount = booksCount;
        this.fine = fine;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBooksCount() {
        return booksCount;
    }

    public void setBooksCount(int booksCount) {
        if (booksCount >= 0) {
            this.booksCount = booksCount;
        }
    }

    public double getFine() {
        return fine;
    }

    public void setFine(double fine) {
        if (fine >= 0) {
            this.fine = fine;
        }
    }

    // Возвращает значение
    public boolean hasFine() {
        return fine > 0;
    }

    // Меняет состояние
    public void takeBook() {
        booksCount++;
    }
}