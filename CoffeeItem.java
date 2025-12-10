/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author Toshiba
 */
public class CoffeeItem {
      private String name;
    private String size; // small, medium, large
    private double price;
    private int stock;

    public CoffeeItem(String name, String size, double price, int stock) {
        this.name = name;
        this.size = size;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { return name; }
    public String getSize() { return size; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }

    public boolean isAvailable() { return stock > 0; }

    @Override
    public String toString() {
        return name + " (" + size + ") - $" + price + " - Stock: " + stock;
    }
}
