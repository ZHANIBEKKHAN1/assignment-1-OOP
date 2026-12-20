package library;

public class Library {
    private String name;
    private int capacity;
    private boolean open;

    public Library() {
        this.name = "City Library";
        this.capacity = 500;
        this.open = true;
    }

    public Library(String name, int capacity, boolean open) {
        this.name = name;
        this.capacity = capacity;
        this.open = open;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    // Возвращает значение
    public String getStatus() {
        return name + " (capacity: " + capacity + ") is " + (open ? "Open" : "Closed");
    }

    // Меняет состояние
    public void closeLibrary() {
        open = false;
    }
}