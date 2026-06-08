package business;

import model.Drink;

public class MenuManager {
    private Drink[] menu;
    private int count;

    public MenuManager() {
        this.menu = new Drink[100];
        this.count = 0;
    }

    public Drink[] getMenu() {
        return menu;
    }

    public int getCount() {
        return count;
    }

    public void addDrink(Drink drink) {
        if (count < menu.length) {
            menu[count++] = drink;
        } else {
            System.out.println("Danh muc cua quan da day, khong the them mon!");
        }
    }

    public int findDrinkIndexById(String id) {
        for (int i = 0; i < count; i++) {
            if (menu[i].getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    public void deleteDrink(int index) {
        for (int i = index; i < count - 1; i++) {
            menu[i] = menu[i + 1];
        }
        menu[count - 1] = null;
        count--;
    }

    public void applyGlobalDiscount(double percentage) {
        for (int i = 0; i < count; i++) {
            menu[i].applyDiscount(percentage);
        }
    }

    public double calculateAveragePrice() {
        if (count == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += menu[i].getPrice();
        }
        return total / count;
    }
}