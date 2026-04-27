package controller;

public class BookItem{
    private int id;
    private String name;
    private int quantity;

    public BookItem(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    // Setters (Nếu cần)
    public void setQuantity(int quantity) { this.quantity = quantity; }
}