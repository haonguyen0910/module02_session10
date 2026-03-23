package bai5;

import java.util.ArrayList;
import java.util.Scanner;

public class ZooApp {
    private static ArrayList<Animal> animals = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Khởi tạo các đối tượng ban đầu
        initializeAnimals();

        int choice;
        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    function1();
                    break;
                case 2:
                    function2();
                    break;
                case 3:
                    function3();
                    break;
                case 4:
                    function4();
                    break;
                case 5:
                    function5();
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Chức năng không hợp lệ!");
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    // Hiển thị menu
    private static void showMenu() {
        System.out.println("====== ZOO MANAGEMENT MENU ======");
        System.out.println("1. Tạo đối tượng và hiển thị thông tin");
        System.out.println("2. Kiểm tra Overriding: makeSound()");
        System.out.println("3. Kiểm tra Overloading: eat()");
        System.out.println("4. Kiểm tra da hình runtime (Animal array)");
        System.out.println("5. Gọi phương thức đặc trưng từng loài");
        System.out.println("0. Thoát");
        System.out.println("===========================");
    }

    // Khởi tạo các đối tượng
    private static void initializeAnimals() {
        animals.add(new Dog("Buddy", 3, true));
        animals.add(new Cat("Mimi", 2, true));
        animals.add(new Elephant("Dumbo", 10, false));
    }

    // Chức năng 1: Tạo đối tượng và hiển thị thông tin
    private static void function1() {
        System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
        for (Animal animal : animals) {
            animal.showInfo();
        }
    }

    // Chức năng 2: Kiểm tra Overriding: makeSound()
    private static void function2() {
        System.out.println("--- OVERRIDING: makeSound() ---");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    // Chức năng 3: Kiểm tra Overloading: eat()
    private static void function3() {
        System.out.println("--- OVERLOADING: eat() ---");
        // Test overloading với Dog
        Dog dog = (Dog) animals.get(0);
        dog.eat();
        dog.eat("meat");

        // Test với Cat
        Cat cat = (Cat) animals.get(1);
        cat.eat("fish");

        // Test với Elephant
        Elephant elephant = (Elephant) animals.get(2);
        elephant.eat();
    }

    // Chức năng 4: Kiểm tra đa hình runtime (Animal array)
    private static void function4() {
        System.out.println("--- POLYMORPHISM RUNTIME ---");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    // Chức năng 5: Gọi phương thức đặc trưng từng loài
    private static void function5() {
        System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");

        // Dog
        Dog dog = (Dog) animals.get(0);
        dog.fetchBall();

        // Cat
        Cat cat = (Cat) animals.get(1);
        cat.climbTree();

        // Elephant
        Elephant elephant = (Elephant) animals.get(2);
        elephant.sprayWater();
    }
}
