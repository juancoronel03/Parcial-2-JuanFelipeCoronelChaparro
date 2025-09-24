package View;

import Model.*;
import java.util.*;
import Logic.LibraryService;

public class LibraryView {
   
    private LibraryService service;
    private Scanner sc;

    public LibraryView(LibraryService service) {
        this.service = service;
        this.sc = new Scanner(System.in);
    }

  
    public void showMenu() {
        int option;
        do {
            System.out.println("\n--- Sistema de Biblioteca Felipe Coronel ---");
            System.out.println("1. ver libros");
            System.out.println("2. adquirir libro");
            System.out.println("3. Mostrar prestamos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            option = sc.nextInt(); sc.nextLine();

            switch (option) {
                case 1 -> listBooks();
                case 2 -> loanBook();
                case 3 -> showLoans();
            }
        } while (option != 0);
    }


    private void listBooks() {
        for (Book b : service.getBooks()) System.out.println(b);
    }

    private void loanBook() {
        System.out.print("ID de usuario: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nombre de usuario: ");
        String name = sc.nextLine();
        System.out.println("numero de celular: " );
        String phoneNumber = sc.nextLine();
        User u = service.getOrCreateUser(id, name);
        


    
        listBooks();
        System.out.print("ID del libro: ");
        int bookId = sc.nextInt(); sc.nextLine();
        Book book = service.findBook(bookId);

        if (book != null && book.getStock() > 0) {
            book.reduceStock();
            Loan loan = new Loan(book, u);
            u.addLoan(loan);
            System.out.println("Prestamo registrado: " + loan);
        } else {
            System.out.println("Libro no disponible.");
        }

        System.out.println("como desea pagar el libro: ");
        System.out.println("1. Tarjeta de credito");
        System.out.println("2. Transferencia bancaria");
        int paymentOption = Integer.parseInt(sc.nextLine());
    
       
    } 
     
    private void showLoans() {
        for (User u : service.getUsers()) {
            for (Loan l : u.getLoans()) System.out.println(l);
        }
    }
}
