package co.istad.jdbc;

import co.istad.jdbc.dao.DbConfig.Product.ProductDao;
import co.istad.jdbc.dao.DbConfig.Product.ProductDaoImpl;
import co.istad.jdbc.model.Product;

import java.util.List;
import java.util.Scanner;

public class ProductApp {

    private static final ProductDao productDao = new ProductDaoImpl();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        printMenu();
        System.out.print("\nEnter menu option: -> ");
        int option = sc.nextInt();

        if (option == 1) {
            listAll();
        }
    }

    static void printMenu() {
        System.out.println("--------------------------------------------------");
        System.out.println("                 Application Menu                ");
        System.out.println("--------------------------------------------------");
        System.out.println(" 1) List All    2) Search    3) Add new    4) Update");
        System.out.println(" 5) Delete      0) Exit");
        System.out.println("--------------------------------------------------");
    }

    static void listAll() {
        List<Product> products = productDao.findAll();

        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("| %-3s | %-6s | %-15s | %-7s | %-5s | %-10s |\n",
                "ID", "CODE", "NAME", "PRICE", "QTY", "IS_DELETED");
        System.out.println("---------------------------------------------------------------------------------");

        for (Product p : products) {
            System.out.printf("| %-3d | %-6s | %-15s | %-7.0f | %-5d | %-10s |\n",
                    p.getId(),
                    p.getCode(),
                    p.getName(),
                    p.getPrice(),
                    p.getQty(),
                    p.isDeleted());
        }

        System.out.println("---------------------------------------------------------------------------------");
    }
}
