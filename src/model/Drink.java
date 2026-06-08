package model;

import java.util.Scanner;

public abstract class Drink implements IPromotion {
    private String id;
    private String name;
    private double price;

    public Drink() {
    }

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract void prepare();

    @Override
    public void applyDiscount(double percentage) {
        this.price = this.price * (1 - percentage / 100);
    }

    public void inputData(Scanner scanner, Drink[] menu, int count) {
        while (true) {
            System.out.print("Nhap ma do uong: ");
            String inputId = scanner.nextLine().trim();
            if (inputId.isEmpty()) {
                System.out.println("Ma do uong khong duoc de trong!");
                continue;
            }
            boolean isExist = false;
            for (int i = 0; i < count; i++) {
                if (menu[i].getId().equalsIgnoreCase(inputId)) {
                    isExist = true;
                    break;
                }
            }
            if (!isExist) {
                this.id = inputId;
                break;
            } else {
                System.out.println("Ma do uong nay da ton tai!");
            }
        }

        while (true) {
            System.out.print("Nhap ten do uong: ");
            this.name = scanner.nextLine().trim();
            if (!this.name.isEmpty()) {
                break;
            }
            System.out.println("Ten do uong khong duoc de trong!");
        }

        while (true) {
            System.out.print("Nhap gia ban: ");
            try {
                this.price = Double.parseDouble(scanner.nextLine());
                if (this.price > 0) {
                    break;
                }
                System.out.println("Gia ban phai lon hon 0!");
            } catch (Exception e) {
                System.out.println("Vui long nhap so thuc hop le!");
            }
        }
    }

    public void displayData() {
        System.out.printf("Ma: %s | Ten: %-15s | Gia: %.2f | Cach pha: ", id, name, price);
        prepare();
    }
}