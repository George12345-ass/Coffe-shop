/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Services;

import Models.CoffeeItem;
import java.util.ArrayList;

/**
 *
 * @author Toshiba
 */
public class CoffeeService {
    private ArrayList<CoffeeItem> menu = new ArrayList<>();

    public CoffeeService() {
        menu.add(new CoffeeItem("Espresso", "Small", 2.5, 10));
        menu.add(new CoffeeItem("Latte", "Medium", 3.5, 8));
        menu.add(new CoffeeItem("Cappuccino", "Large", 4.0, 5));
    }

    public ArrayList<CoffeeItem> getMenu() { return menu; }

    public void addCoffee(String name, String size, double price, int stock) {
        menu.add(new CoffeeItem(name, size, price, stock));
    }

    public boolean deleteCoffee(String name) {
        return menu.removeIf(c -> c.getName().equalsIgnoreCase(name));
    }

    public boolean orderCoffee(int index, int quantity) {
        if(index < 0 || index >= menu.size()) return false;
        CoffeeItem c = menu.get(index);
        if(c.getStock() >= quantity) {
            c.setStock(c.getStock() - quantity);
            return true;
        }
        return false;
    }
}
