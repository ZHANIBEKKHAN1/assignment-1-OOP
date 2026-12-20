package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Создаём объекты обоими конструкторами
        Book b1 = new Book();
        Book b2 = new Book("1984", 328, false);
        Book b3 = new Book("Clean Code", 464, true);

        // Ввод с клавиатуры (Scanner)
        System.out.print("Enter title for new book: ");
        String title = scanner.nextLine();
        System.out.print("Enter pages: ");
        int pages = scanner.nextInt();

        Book b4 = new Book(title, pages, false);

        // 2. Показываем состояние ДО и ПОСЛЕ изменения через сеттер
        System.out.println("\nBefore change: " + b1.getInfo());
        b1.setTitle("Dune");
        b1.setPages(-50); // проверка валидации (не изменится)
        b1.setPages(412);
        b1.borrowBook();
        System.out.println("After change: " + b1.getInfo());

        // 3. Работа с Reader
        Reader reader = new Reader("Alex", 1, 5.5);
        System.out.println("\nReader: " + reader.getName() + ", has fine: " + reader.hasFine());
        reader.takeBook();
        System.out.println("Books after takeBook(): " + reader.getBooksCount());

        // 4. Работа с Library
        Library lib = new Library();
        System.out.println("\n" + lib.getStatus());
        lib.closeLibrary();
        System.out.println("After close: " + lib.getStatus());

        // 5. Массив из 3+ объектов и цикл
        Book[] books = {b1, b2, b3, b4};
        System.out.println("\nAll books:");
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].getInfo());
        }

        // 6. Вызов static-метода через имя класса
        System.out.println("\nTotal books created: " + Book.getTotalBooks());

        scanner.close();
    }
}