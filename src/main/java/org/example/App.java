package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        ProductRepository repo = context.getBean(ProductRepository.class);
        Scanner scanner = new Scanner(System.in);

        Cart cart = context.getBean(CartService.class);

        while (true) {
            System.out.println("\n1. Показати всі товари");
            System.out.println("2. Додати в кошик");
            System.out.println("3. Видалити з кошика");
            System.out.println("4. Показати кошик");
            System.out.println("0. Вихід");
            System.out.print(">> ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введено не число, спробуйте ще раз.");
                continue;
            }

            switch (choice) {
                case 1 -> repo.getAll().forEach(System.out::println);
                case 2 -> {
                    System.out.print("ID товару: ");
                    int id;
                    try {
                        id = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Некоректний ID, спробуйте ще раз.");
                        break;
                    }
                    Product p = repo.getById(id);
                    if (p != null) cart.add(p);
                    else System.out.println("Товар не знайдено");
                }
                case 3 -> {
                    System.out.print("ID товару: ");
                    int id;
                    try {
                        id = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Некоректний ID, спробуйте ще раз.");
                        break;
                    }
                    cart.remove(id);
                }
                case 4 -> cart.showCart();
                case 0 -> {
                    System.out.println("До побачення!");
                    scanner.close();
                    context.close();
                    return;
                }
                default -> System.out.println("Невірний вибір");
            }
        }
    }
}
