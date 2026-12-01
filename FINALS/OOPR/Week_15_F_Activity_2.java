import java.util.ArrayList;
import java.util.Scanner;

public class Week15Activity2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==================================================");
            System.out.println("        WEEK 15 - ACTIVITY 2: JAVA OOP");
            System.out.println("==================================================");
            System.out.println("1.  Program 1: Animal Sound Simulator");
            System.out.println("2.  Program 2: Area Calculator");
            System.out.println("3.  Program 3: Employee Pay Calculator");
            System.out.println("4.  Program 4: Delivery Fee Calculator");
            System.out.println("5.  Program 5: Student Grade Calculator");
            System.out.println("6.  Program 6: Vehicle Rental Billing System");
            System.out.println("7.  Program 7: Bank Account Withdrawal Simulator");
            System.out.println("8.  Program 8: Library Late Fee System");
            System.out.println("9.  Program 9: Online Store Checkout System");
            System.out.println("10. Program 10: Campus Utility Billing System");
            System.out.println("11. Run ALL Programs");
            System.out.println("0.  Exit");
            System.out.println("==================================================");
            System.out.print("Select a program (0-11): ");

            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number (0-11): ");
                scanner.next();
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1: AnimalDemo.main(new String[]{}); break;
                case 2: ShapeDemo.main(new String[]{}); break;
                case 3: EmployeeDemo.main(new String[]{}); break;
                case 4: DeliveryDemo.main(new String[]{}); break;
                case 5: StudentDemo.main(new String[]{}); break;
                case 6: RentalDemo.main(new String[]{}); break;
                case 7: BankDemo.main(new String[]{}); break;
                case 8: LibraryDemo.main(new String[]{}); break;
                case 9: CheckoutDemo.main(new String[]{}); break;
                case 10: UtilityBillingDemo.main(new String[]{}); break;
                case 11:
                    AnimalDemo.main(new String[]{});
                    ShapeDemo.main(new String[]{});
                    EmployeeDemo.main(new String[]{});
                    DeliveryDemo.main(new String[]{});
                    StudentDemo.main(new String[]{});
                    RentalDemo.main(new String[]{});
                    BankDemo.main(new String[]{});
                    LibraryDemo.main(new String[]{});
                    CheckoutDemo.main(new String[]{});
                    UtilityBillingDemo.main(new String[]{});
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Please select a valid option (0-11).");
            }
        } while (choice != 0);

        scanner.close();
    }

    // =========================================================================
    // PROGRAM 1: Animal Sound Simulator
    // =========================================================================
    public static class AnimalDemo {
        abstract static class Animal {
            private String name;

            public Animal(String name) {
                this.name = name;
            }

            public String getName() {
                return name;
            }

            public abstract String makeSound();
        }

        static class Dog extends Animal {
            public Dog(String name) {
                super(name);
            }

            @Override
            public String makeSound() {
                return "Bark";
            }
        }

        static class Cat extends Animal {
            public Cat(String name) {
                super(name);
            }

            @Override
            public String makeSound() {
                return "Meow";
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 1: Animal Sound Simulator ---");
            Animal dog = new Dog("Bruno");
            Animal cat = new Cat("Luna");

            System.out.println(dog.getName() + ": " + dog.makeSound());
            System.out.println(cat.getName() + ": " + cat.makeSound());
        }
    }

    // =========================================================================
    // PROGRAM 2: Area Calculator
    // =========================================================================
    public static class ShapeDemo {
        abstract static class Shape {
            private String name;

            public Shape(String name) {
                this.name = name;
            }

            public String getName() {
                return name;
            }

            public abstract double calculateArea();
        }

        static class Rectangle extends Shape {
            private double length;
            private double width;

            public Rectangle(String name, double length, double width) {
                super(name);
                if (length <= 0 || width <= 0) {
                    throw new IllegalArgumentException("Dimensions must be positive.");
                }
                this.length = length;
                this.width = width;
            }

            @Override
            public double calculateArea() {
                return length * width;
            }
        }

        static class Circle extends Shape {
            private double radius;

            public Circle(String name, double radius) {
                super(name);
                if (radius <= 0) {
                    throw new IllegalArgumentException("Radius must be positive.");
                }
                this.radius = radius;
            }

            @Override
            public double calculateArea() {
                return Math.PI * radius * radius;
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 2: Area Calculator ---");
            Shape rect = new Rectangle("Rectangle (5 × 4)", 5, 4);
            Shape circle = new Circle("Circle (radius 3)", 3);

            System.out.printf("%s: %.2f%n", rect.getName(), rect.calculateArea());
            System.out.printf("%s: %.2f%n", circle.getName(), circle.calculateArea());
        }
    }

    // =========================================================================
    // PROGRAM 3: Employee Pay Calculator
    // =========================================================================
    public static class EmployeeDemo {
        abstract static class Employee {
            private String employeeId;
            private String name;

            public Employee(String employeeId, String name) {
                this.employeeId = employeeId;
                this.name = name;
            }

            public String getEmployeeId() {
                return employeeId;
            }

            public String getName() {
                return name;
            }

            public abstract double calculatePay();
        }

        static class SalariedEmployee extends Employee {
            private double fixedPay;

            public SalariedEmployee(String employeeId, String name, double fixedPay) {
                super(employeeId, name);
                if (fixedPay < 0) {
                    throw new IllegalArgumentException("Fixed pay cannot be negative.");
                }
                this.fixedPay = fixedPay;
            }

            @Override
            public double calculatePay() {
                return fixedPay;
            }
        }

        static class HourlyEmployee extends Employee {
            private double hoursWorked;
            private double hourlyRate;

            public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
                super(employeeId, name);
                if (hoursWorked < 0 || hourlyRate < 0) {
                    throw new IllegalArgumentException("Hours and rate cannot be negative.");
                }
                this.hoursWorked = hoursWorked;
                this.hourlyRate = hourlyRate;
            }
            public double getHoursWorked() {
                return hoursWorked;
            }

            public double getHourlyRate() {
                return hourlyRate;
            }

            @Override
            public double calculatePay() {
                return hoursWorked * hourlyRate;
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 3: Employee Pay Calculator ---");
            Employee emp1 = new SalariedEmployee("E101", "Ana", 15000.00);
            Employee emp2 = new HourlyEmployee("E102", "Ben", 20, 200.00);

            System.out.printf("%s | %s | PHP %,.2f%n", emp1.getEmployeeId(), emp1.getName(), emp1.calculatePay());
            HourlyEmployee he = (HourlyEmployee) emp2;
            System.out.printf("%s | %s | PHP %,.2f (%.0f hours at PHP %.0f per hour)%n",
                    emp2.getEmployeeId(), emp2.getName(), emp2.calculatePay(), he.getHoursWorked(), he.getHourlyRate());
        }
    }

    // =========================================================================
    // PROGRAM 4: Delivery Fee Calculator
    // =========================================================================
    public static class DeliveryDemo {
        abstract static class Delivery {
            private String trackingNumber;

            public Delivery(String trackingNumber) {


                          this.trackingNumber = trackingNumber;
        }

        public String getTrackingNumber() {
            return trackingNumber;
        }

        public abstract double calculateFee();
    }

    static class StandardDelivery extends Delivery {
        private double baseFee;

        public StandardDelivery(String trackingNumber, double baseFee) {
            super(trackingNumber);
            if (baseFee < 0) {
                throw new IllegalArgumentException("Base fee cannot be negative.");
            }
            this.baseFee = baseFee;
        }

        @Override
        public double calculateFee() {
            return baseFee;
        }
    }

    static class ExpressDelivery extends Delivery {
        private double baseFee;
        private double expressSurcharge;
        public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
            super(trackingNumber);
            if (baseFee < 0 || expressSurcharge < 0) {
                throw new IllegalArgumentException("Fees cannot be negative.");
            }
            this.baseFee = baseFee;
            this.expressSurcharge = expressSurcharge;
        }

        public double getBaseFee() {
            return baseFee;
        }

        public double getExpressSurcharge() {
            return expressSurcharge;
        }

        @Override
        public double calculateFee() {
            return baseFee + expressSurcharge;
        }
    }

    public static void main(String[] args) {
        System.out.println("\n--- Program 4: Delivery Fee Calculator ---");
        Delivery d1 = new StandardDelivery("D101", 80.00);
        Delivery d2 = new ExpressDelivery("D102", 80.00, 50.00);
        System.out.printf("%s | Standard | PHP %.2f%n", d1.getTrackingNumber(), d1.calculateFee());
        ExpressDelivery ed = (ExpressDelivery) d2;
        System.out.printf("%s | Express | PHP %.2f (PHP %.0f base fee plus PHP %.0f surcharge)%n",
                d2.getTrackingNumber(), d2.calculateFee(), ed.getBaseFee(), ed.getExpressSurcharge());
    }
}

// =========================================================================
// PROGRAM 5: Student Grade
      // =========================================================================
    public static class StudentDemo {
        abstract static class Student {
            private String studentId;
            private String name;

            public Student(String studentId, String name) {
                this.studentId = studentId;
                this.name = name;
            }

            public String getStudentId() {
                return studentId;
            }

            public String getName() {
                return name;
            }

            public abstract double calculateGrade();
        }

        static class LectureStudent extends Student {
            private double quizScore;
            private double examScore;

            public LectureStudent(String studentId, String name, double quizScore, double examScore) {
                super(studentId, name);
                if (quizScore < 0 || quizScore > 100 || examScore < 0 || examScore > 100) {
                    throw new IllegalArgumentException("Scores must be between 0 and 100.");
                }
                this.quizScore = quizScore;
                this.examScore = examScore;
            }

            public double getQuizScore() {
                return quizScore;
            }

            public double getExamScore() {
                return examScore;
            }

            @Override
            public double calculateGrade() {
                return (quizScore * 0.40) + (examScore * 0.60);
            }
        }

        static class LabStudent extends Student {
            private double activityScore;
            private double practicalScore;

            public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
                super(studentId, name);
                if (activityScore < 0 || activityScore > 100 || practicalScore < 0 || practicalScore > 100) {                    throw new IllegalArgumentException("Scores must be between 0 and 100.");
                }
                this.activityScore = activityScore;
                this.practicalScore = practicalScore;
            }

            public double getActivityScore() {
                return activityScore;
            }

            public double getPracticalScore() {
                return practicalScore;
            }

            @Override
            public double calculateGrade() {
                return (activityScore * 0.50) + (practicalScore * 0.50);
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 5: Student Grade Calculator ---");
            Student s1 = new LectureStudent("S101", "Mia", 80, 90);
            Student s2 = new LabStudent("S102", "Leo", 85, 95);
            LectureStudent lec = (LectureStudent) s1;
            System.out.printf("%s | %s | %.2f (quiz %.0f, exam %.0f)%n",
                    s1.getStudentId(), s1.getName(), s1.calculateGrade(), lec.getQuizScore(), lec.getExamScore());
            LabStudent lab = (LabStudent) s2;
            System.out.printf("%s | %s | %.2f (activity %.0f, practical %.0f)%n",
                    s2.getStudentId(), s2.getName(), s2.calculateGrade(), lab.getActivityScore(), lab.getPracticalScore());
        }
    }

    // =========================================================================
    // PROGRAM 6: Vehicle Rental Billing System
    // =========================================================================
      public static class RentalDemo {
        abstract static class RentalVehicle {
            private String plateNumber;
            private int rentalDays;

            public RentalVehicle(String plateNumber, int rentalDays) {
                if (rentalDays < 1) {
                    throw new IllegalArgumentException("Rental period must be at least 1 day.");
                }
                this.plateNumber = plateNumber;
                this.rentalDays = rentalDays;
            }

            public String getPlateNumber() {
                return plateNumber;
            }

            public int getRentalDays() {
                return rentalDays;
            }

            public abstract double calculateRentalCost();
        }

        static class Car extends RentalVehicle {
            private final double dailyRate = 1500.00;

            public Car(String plateNumber, int rentalDays) {
                super(plateNumber, rentalDays);
            }

            @Override
            public double calculateRentalCost() {
                return dailyRate * getRentalDays();
            }
        }

        static class Motorcycle extends RentalVehicle {
            private final double dailyRate = 600.00;
            private final double discountRate = 0.10;

            public Motorcycle(String plateNumber, int rentalDays) {
                super(plateNumber, rentalDays);
            }

            @Override
            public double calculateRentalCost() {
                double total = dailyRate * getRentalDays();
                if (getRentalDays() >= 3) {
                    total -= total * discountRate;
                }
                return total;
            }
        }
        static class Van extends RentalVehicle {
            private final double dailyRate = 2000.00;
            private final double cleaningFee = 500.00;

            public Van(String plateNumber, int rentalDays) {
                super(plateNumber, rentalDays);
            }

            @Override
            public double calculateRentalCost() {
                return (dailyRate * getRentalDays()) + cleaningFee;
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 6: Vehicle Rental Billing System ---");
            RentalVehicle[] vehicles = {
                new Car("ABC-123", 3),
                new Motorcycle("XYZ-789", 3),
                new Van("VAN-456", 3)
            };

            double combinedTotal = 0;
            System.out.printf("Three days each: Car PHP %,.2f | Motorcycle PHP %,.2f | Van PHP %,.2f%n",
                    vehicles[0].calculateRentalCost(),
                    vehicles[1].calculateRentalCost(),
                    vehicles[2].calculateRentalCost());

            for (RentalVehicle v : vehicles) {
                combinedTotal += v.calculateRentalCost();
            }
            System.out.printf("Combined total: PHP %,.2f%n", combinedTotal);
        }
    }

    // =========================================================================
    // PROGRAM 7: Bank Account Withdrawal Simulator
    // =========================================================================
      public static class BankDemo {
        abstract static class BankAccount {
            private String accountNumber;
            private double balance;

            public BankAccount(String accountNumber, double openingBalance) {
                if (openingBalance < 0) {
                    throw new IllegalArgumentException("Opening balance cannot be negative.");
                }
                this.accountNumber = accountNumber;
                this.balance = openingBalance;
            }

            public String getAccountNumber() {
                return accountNumber;
            }

            public double getBalance() {
                return balance;
            }

            public void deposit(double amount) {
                if (amount <= 0) {
                    throw new IllegalArgumentException("Deposit amount must be positive.");
                }
                balance += amount;
            }

            protected boolean debit(double amount) {
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    return true;
                }
                return false;
            }

            public abstract boolean withdraw(double amount);
        }

        static class SavingsAccount extends BankAccount {
            private final double minMaintainingBalance = 500.00;

            public SavingsAccount(String accountNumber, double openingBalance) {
                super(accountNumber, openingBalance);
            }

            @Override
            public boolean withdraw(double amount) {
                if (amount <= 0 || (getBalance() - amount) < minMaintainingBalance) {
                    return false;
                }
                return debit(amount);
            }
        }

        static class CheckingAccount extends BankAccount {
            private final double transactionFee = 20.00;

            public CheckingAccount(String accountNumber, double openingBalance) {
                super(accountNumber, openingBalance);
            }

            @Override
            public boolean withdraw(double amount) {                if (amount <= 0) {
                    return false;
                }
                double totalDeduction = amount + transactionFee;
                if (getBalance() >= totalDeduction) {
                    return debit(totalDeduction);
                }
                return false;
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 7: Bank Account Withdrawal Simulator ---");
            BankAccount[] accounts = {
                new SavingsAccount("SA-001", 1000.00),
                new CheckingAccount("CA-001", 1000.00)
            };

            for (BankAccount acc : accounts) {
                String label = (acc instanceof SavingsAccount) ? "Savings" : "Checking";
                boolean firstOk = acc.withdraw(400.00);
                double afterFirst = acc.getBalance();
                boolean secondOk = acc.withdraw(200.00);
                double afterSecond = acc.getBalance();
                System.out.printf("%s: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                        label,
                        afterFirst, (firstOk ? "" : " (rejected)"),
                        afterSecond, (secondOk ? "" : " (rejected)"));
            }
        }
    }

    // =========================================================================
    // PROGRAM 8: Library Late Fee System
    // =========================================================================
      public static class LibraryDemo {
        abstract static class LibraryItem {
            private String itemId;
            private String title;
            private int daysOverdue;

            public LibraryItem(String itemId, String title, int daysOverdue) {
                this.itemId = itemId;
                this.title = title;
                setDaysOverdue(daysOverdue);
            }

            public String getItemId() {
                return itemId;
            }

            public String getTitle() {
                return title;
            }

            public int getDaysOverdue() {
                return daysOverdue;
            }

            public void setDaysOverdue(int daysOverdue) {
                if (daysOverdue < 0) {
                    throw new IllegalArgumentException("Days overdue cannot be negative.");
                }
                this.daysOverdue = daysOverdue;
            }

            public abstract double calculateLateFee();
        }

        static class Book extends LibraryItem {
            private final double ratePerDay = 5.00;

            public Book(String itemId, String title, int daysOverdue) {
                super(itemId, title, daysOverdue);
            }

            @Override
            public double calculateLateFee() {
                return getDaysOverdue() * ratePerDay;
            }
        }

        static class Magazine extends LibraryItem {
            private final double ratePerDay = 3.00;
            private final double maxCap = 30.00;

            public Magazine(String itemId, String title, int daysOverdue) {
                super(itemId, title, daysOverdue);
            }

            @Override
            public double calculateLateFee() {
                return Math.min(getDaysOverdue() * ratePerDay, maxCap);
            }        }

        static class DVD extends LibraryItem {
            private final double ratePerDay = 10.00;

            public DVD(String itemId, String title, int daysOverdue) {
                super(itemId, title, daysOverdue);
            }

            @Override
            public double calculateLateFee() {
                return getDaysOverdue() * ratePerDay;
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 8: Library Late Fee System ---");
            ArrayList<LibraryItem> items = new ArrayList<>();
            items.add(new Book("B01", "Java Programming", 4));
            items.add(new Magazine("M01", "Tech Monthly", 12));
            items.add(new DVD("D01", "OOP Documentary", 0));

            double totalFees = 0;
            int itemsWithFee = 0;

            for (int i = 0; i < items.size(); i++) {
                LibraryItem item = items.get(i);
                double fee = item.calculateLateFee();
                totalFees += fee;
                if (fee > 0) {
                    itemsWithFee++;
                }
                String type = item.getClass().getSimpleName();
                System.out.printf("%s (%d days): PHP %.2f%s",
                        type, item.getDaysOverdue(), fee, (i < items.size() - 1 ? " | " : "%n"));
            }
            System.out.printf("Total: PHP %.2f across %d items%n", totalFees, itemsWithFee);
        }
    }

    // =========================================================================
    // PROGRAM 9: Online Store Checkout System
    // =========================================================================
      public static class CheckoutDemo {
        abstract static class Product {
            private String name;
            private double unitPrice;
            private int quantity;

            public Product(String name, double unitPrice, int quantity) {
                if (unitPrice < 0 || quantity < 1) {
                    throw new IllegalArgumentException("Invalid unit price or quantity.");
                }
                this.name = name;
                this.unitPrice = unitPrice;
                this.quantity = quantity;
            }

            public String getName() {
                return name;
            }

            public double getUnitPrice() {
                return unitPrice;
            }

            public int getQuantity() {
                return quantity;
            }

            public double getBaseSubtotal() {
                return unitPrice * quantity;
            }

            public abstract double calculateSubtotal();
        }

        static class RegularProduct extends Product {
            public RegularProduct(String name, double unitPrice, int quantity) {
                super(name, unitPrice, quantity);
            }

            @Override
            public double calculateSubtotal() {
                return getBaseSubtotal();
            }
        }

        static class DiscountedProduct extends Product {
            private double discountPercent;

            public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
                super(name, unitPrice, quantity);
                if (discountPercent < 0 || discountPercent > 100) {
                    throw new IllegalArgumentException("Discount percentage must be between 0 and 100.");
                }
                this.discountPercent = discountPercent;
            }

            public double getDiscountPercent() {
                return discountPercent;
            }

            @Override
            public double calculateSubtotal() {
                return getBaseSubtotal() * (1.0 - (discountPercent / 100.0));
            }
        }
        static class BundleProduct extends Product {            public BundleProduct(String name, double unitPrice, int quantity) {
                super(name, unitPrice, quantity);
            }

            @Override
            public double calculateSubtotal() {
                int groupsOfThree = getQuantity() / 3;
                int remainder = getQuantity() % 3;
                int billableUnits = (groupsOfThree * 2) + remainder;
                return billableUnits * getUnitPrice();
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 9: Online Store Checkout System ---");
            ArrayList<Product> cart = new ArrayList<>();
            cart.add(new RegularProduct("Regular", 100.00, 2));
            cart.add(new DiscountedProduct("Discounted", 200.00, 3, 10));
            cart.add(new BundleProduct("Bundle", 50.00, 7));

            double grandTotal = 0;
            for (Product p : cart) {
                grandTotal += p.calculateSubtotal();
            }

            Product p0 = cart.get(0);
            DiscountedProduct p1 = (DiscountedProduct) cart.get(1);
            Product p2 = cart.get(2);

            System.out.printf("%s (%d × PHP %.0f): PHP %.2f | %s (%d × PHP %.0f, %.0f%% off): PHP %.2f%n",
                    p0.getName(), p0.getQuantity(), p0.getUnitPrice(), p0.calculateSubtotal(),
                    p1.getName(), p1.getQuantity(), p1.getUnitPrice(), p1.getDiscountPercent(), p1.calculateSubtotal());
            System.out.printf("%s (%d × PHP %.0f): PHP %.2f | Grand total: PHP %.2f%n",
                    p2.getName(), p2.getQuantity(), p2.getUnitPrice(), p2.calculateSubtotal(), grandTotal);
        }
    }

    // =========================================================================
    // PROGRAM 10: Campus Utility Billing System
    // =========================================================================
      public static class UtilityBillingDemo {
        abstract static class UtilityAccount {
            private String accountNumber;
            private String accountHolder;

            public UtilityAccount(String accountNumber, String accountHolder) {
                this.accountNumber = accountNumber;
                this.accountHolder = accountHolder;
            }

            public String getAccountNumber() {
                return accountNumber;
            }

            public String getAccountHolder() {
                return accountHolder;
            }

            public abstract double calculateBill();        }

        static class ElectricityAccount extends UtilityAccount {
            private double kwhUsed;

            public ElectricityAccount(String accountNumber, String accountHolder, double kwhUsed) {
                super(accountNumber, accountHolder);
                if (kwhUsed < 0) {
                    throw new IllegalArgumentException("Usage cannot be negative.");
                }
                this.kwhUsed = kwhUsed;
            }

            public double getKwhUsed() {
                return kwhUsed;
            }

            @Override
            public double calculateBill() {
                if (kwhUsed <= 100) {
                    return kwhUsed * 10.0;
                }
                              return (100 * 10.0) + ((kwhUsed - 100) * 15.0);
            }
        }

        static class WaterAccount extends UtilityAccount {
            private double cubicMetersUsed;

            public WaterAccount(String accountNumber, String accountHolder, double cubicMetersUsed) {
                super(accountNumber, accountHolder);
                if (cubicMetersUsed < 0) {
                    throw new IllegalArgumentException("Usage cannot be negative.");
                }
                this.cubicMetersUsed = cubicMetersUsed;
            }

            public double getCubicMetersUsed() {
                return cubicMetersUsed;
            }

            @Override
            public double calculateBill() {                if (cubicMetersUsed <= 10) {
                    return cubicMetersUsed * 20.0;
                }
                return (10 * 20.0) + ((cubicMetersUsed - 10) * 35.0);
            }
        }

        static class InternetAccount extends UtilityAccount {
            private double gbUsed;

            public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
                super(accountNumber, accountHolder);
                if (gbUsed < 0) {
                    throw new IllegalArgumentException("Usage cannot be negative.");
                }
                this.gbUsed = gbUsed;
            }

            public double getGbUsed() {
                return gbUsed;
                          }

            @Override
            public double calculateBill() {
                double basePlan = 999.0;
                if (gbUsed > 100) {
                    return basePlan + ((gbUsed - 100) * 10.0);
                }
                return basePlan;
            }
        }

        public static void main(String[] args) {
            System.out.println("\n--- Program 10: Campus Utility Billing System ---");
            UtilityAccount[] accounts = {
                new ElectricityAccount("U101", "Main Building", 120),
                new WaterAccount("U102", "Science Lab", 15),
                new InternetAccount("U103", "Library", 120)
            };

                        UtilityAccount highestAccount = accounts[0];
            for (UtilityAccount acc : accounts) {
                if (acc.calculateBill() > highestAccount.calculateBill()) {
                    highestAccount = acc;
                }
            }

            ElectricityAccount elec = (ElectricityAccount) accounts[0];
            WaterAccount water = (WaterAccount) accounts[1];
            InternetAccount net = (InternetAccount) accounts[2];


            System.out.printf("Electricity (%.0f kWh): PHP %,.2f | Water (%.0f m³): PHP %,.2f%n",
                    elec.getKwhUsed(), elec.calculateBill(),
                    water.getCubicMetersUsed(), water.calculateBill());
            String highestName = highestAccount.getClass().getSimpleName().replace("Account", "");
            System.out.printf("Internet (%.0f GB): PHP %,.2f | Highest bill: %s, PHP %,.2f%n",
                    net.getGbUsed(), net.calculateBill(), highestName, highestAccount.calculateBill());
        }
    }
}
