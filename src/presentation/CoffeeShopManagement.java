package presentation;

import business.MenuManager;
import java.util.Scanner;
import model.Coffee;
import model.Drink;
import model.FruitTea;

public class CoffeeShopManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MenuManager manager = new MenuManager();

        while (true) {
            System.out.println("================ HE THONG COFFEESHOP PRO ================");
            System.out.println("1. Them mon moi vao Menu");
            System.out.println("2. Hien thi danh sach Menu");
            System.out.println("3. Ap dung ma giam gia (%)");
            System.out.println("4. Xoa mon khoi Menu");
            System.out.println("5. Thong ke gia tien trung binh");
            System.out.println("6. Thoat");
            System.out.println("=========================================================");
            System.out.print("Lua chon cua ban: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Dinh dang khong hop le! Vui long nhap so nguyen.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Chon loai do uong (1. Coffee | 2. Fruit Tea): ");
                    int type = -1;
                    try {
                        type = Integer.parseInt(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("Lua chon phai la so!");
                        break;
                    }

                    if (type == 1) {
                        Coffee coffee = new Coffee();
                        coffee.inputData(scanner, manager.getMenu(), manager.getCount());
                        manager.addDrink(coffee);
                        System.out.println("Them Coffee vao menu thanh cong!");
                    } else if (type == 2) {
                        FruitTea fruitTea = new FruitTea();
                        fruitTea.inputData(scanner, manager.getMenu(), manager.getCount());
                        manager.addDrink(fruitTea);
                        System.out.println("Them Fruit Tea vao menu thanh cong!");
                    } else {
                        System.out.println("Loai do uong khong hop le!");
                    }
                    break;

                case 2:
                    if (manager.getCount() == 0) {
                        System.out.println("Menu hien tai dang trong!");
                    } else {
                        System.out.println("--- MENU DO UONG CUA QUAN ---");
                        for (int i = 0; i < manager.getCount(); i++) {
                            manager.getMenu()[i].displayData();
                        }
                    }
                    break;

                case 3:
                    if (manager.getCount() == 0) {
                        System.out.println("Menu dang trong, khong the ap dung giam gia!");
                        break;
                    }
                    while (true) {
                        System.out.print("Nhap phan tram giam gia (0 - 100%): ");
                        try {
                            double percent = Double.parseDouble(scanner.nextLine());
                            if (percent >= 0 && percent <= 100) {
                                manager.applyGlobalDiscount(percent);
                                System.out.println("Da ap dung giam gia cho toan bo menu!");
                                break;
                            }
                            System.out.println("Phan tram giam gia phai tu 0 den 100!");
                        } catch (Exception e) {
                            System.out.println("Vui long nhap so thuc hop le!");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Nhap ma do uong can xoa: ");
                    String deleteId = scanner.nextLine().trim();
                    int deleteIdx = manager.findDrinkIndexById(deleteId);

                    if (deleteIdx != -1) {
                        manager.deleteDrink(deleteIdx);
                        System.out.println("Da xoa mon khoi danh muc menu thanh cong!");
                    } else {
                        System.out.println("Khong tim thay ma do uong nay!");
                    }
                    break;

                case 5:
                    double avgPrice = manager.calculateAveragePrice();
                    System.out.printf("Gia tien trung binh cua cac do uong trong Menu la: %.2f\n", avgPrice);
                    break;

                case 6:
                    System.out.println("Chuong trinh ket thuc. Tam biet!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Vui long chon cac chuc nang tu 1 den 6!");
                    break;
            }
        }
    }
}