package bai6;

import java.util.ArrayList;
import java.util.Scanner;

public class VehicleApp {
    private static ArrayList<Vehicle> vehicles = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Khởi tạo các phương tiện ban đầu
        initializeVehicles();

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
                case 6:
                    function6();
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
        System.out.println("========== VEHICLE MANAGEMENT MENU ==========");
        System.out.println("1. Hiển thị thông tin tất cả phương tiện");
        System.out.println("2. Kiểm tra Overriding: startEngine()");
        System.out.println("3. Kiểm tra Overloading: move()");
        System.out.println("4. Kiểm tra đa hình runtime (Vehicle array/list)");
        System.out.println("5. Gọi hành vi đặc trưng của từng loại");
        System.out.println("6. Thêm phương tiện mới");
        System.out.println("0. Thoát");
        System.out.println("=====================================");
    }

    // Khởi tạo các phương tiện ban đầu
    private static void initializeVehicles() {
        vehicles.add(new Car("Toyota", 2020, "Gasoline"));
        vehicles.add(new Motorcycle("Honda", 2018, "Gasoline"));
        vehicles.add(new Truck("Volvo", 2022, "Diesel"));
    }

    // Chức năng 1: Hiển thị thông tin tất cả phương tiện
    private static void function1() {
        System.out.println("--- THÔNG TIN PHƯƠNG TIỆN ---");
        for (Vehicle vehicle : vehicles) {
            vehicle.showInfo();
            System.out.println("---");
        }
    }

    // Chức năng 2: Kiểm tra Overriding: startEngine()
    private static void function2() {
        System.out.println("--- OVERRIDING: startEngine() ---");
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
        }
    }

    // Chức năng 3: Kiểm tra Overloading: move()
    private static void function3() {
        System.out.println("--- OVERLOADING: move() ---");
        if (vehicles.size() > 0) {
            Vehicle vehicle = vehicles.get(0);
            vehicle.move();
            vehicle.move(80);
        }
    }

    // Chức năng 4: Kiểm tra đa hình runtime (Vehicle array)
    private static void function4() {
        System.out.println("--- POLYMORPHISM RUNTIME ---");
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
        }
    }

    // Chức năng 5: Gọi hành vi đặc trưng của từng loại
    private static void function5() {
        System.out.println("--- HÀNH VI ĐẶC TRƯNG CỦA TỪNG LOẠI ---");
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof Car) {
                ((Car) vehicle).openTrunk();
            } else if (vehicle instanceof Motorcycle) {
                ((Motorcycle) vehicle).doWheelie();
            } else if (vehicle instanceof Truck) {
                ((Truck) vehicle).loadCargo();
            }
        }
    }

    // Chức năng 6: Thêm phương tiện mới
    private static void function6() {
        System.out.println("--- THÊM PHƯƠNG TIỆN MỚI ---");

        System.out.print("Loại (car/motorcycle/truck): ");
        String type = scanner.nextLine().toLowerCase();

        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Year: ");
        int year = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Fuel Type: ");
        String fuelType = scanner.nextLine();

        // Tạo đối tượng theo loại
        switch (type) {
            case "car":
                vehicles.add(new Car(brand, year, fuelType));
                System.out.println("Đã thêm xe ô tô mới!");
                break;
            case "motorcycle":
                vehicles.add(new Motorcycle(brand, year, fuelType));
                System.out.println("Đã thêm xe máy mới!");
                break;
            case "truck":
                vehicles.add(new Truck(brand, year, fuelType));
                System.out.println("Đã thêm xe tải mới!");
                break;
            default:
                System.out.println("Loại phương tiện không hợp lệ!");
        }
    }
}
