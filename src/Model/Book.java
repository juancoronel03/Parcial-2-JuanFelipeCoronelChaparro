package Model;

public class Book {
    private int id;
    private String title;
    private String author;
    private int stock;
    private double price;

   
    public Book(int id, String title, String author, int stock, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.stock = stock;
        this.price = price;
    }

  
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getStock() { return stock; }
    public double getPrice() { return price; }

    
    public void reduceStock() { 
        if (stock > 0) stock--; 
    }

    
    @Override
    public String toString() {
        return id + " - " + title + " (" + author + ") Stock: " + stock + ", Precio: $" + price;
    }
}
    

