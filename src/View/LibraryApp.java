package View;

import Logic.LibraryService;
public class LibraryApp {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        service.loadBooks("src/persistence/books.csv"); 
        LibraryView view = new LibraryView(service);
        view.showMenu();
    }
}
