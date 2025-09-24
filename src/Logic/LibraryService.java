package Logic;

import Model.*;
import java.io.*;
import java.util.*;

public class LibraryService {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public void loadBooks(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); 
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                books.add(new Book(
                    Integer.parseInt(data[0]),
                    data[1], 
                    data[2], 
                    Integer.parseInt(data[3]), 
                    Double.parseDouble(data[4]) 
                ));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar libros: " + e.getMessage());
        }
    }

    
    public List<Book> getBooks() { return books; }

    public User getOrCreateUser(int id, String name) {
        for (User u : users) {
            if (u.toString().startsWith(id + " ")) return u;
        }
        User newUser = new User(id, name, "");
        users.add(newUser);
        return newUser;
    }

    // Buscar un libro por su ID
    public Book findBook(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    // Getter para obtener todos los usuarios
    public List<User> getUsers() { return users; }
}
