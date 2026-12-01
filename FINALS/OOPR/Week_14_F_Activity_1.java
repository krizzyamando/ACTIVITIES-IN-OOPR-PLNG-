import java.util.Scanner;

public class Week14Activity1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println("   WEEK 14 - ACTIVITY 1: JAVA ARRAYS");
            System.out.println("==========================================");
            System.out.println("1.  Program 1: Exam Score Statistics");
            System.out.println("2.  Program 2: Store Stock Reorder Report");
            System.out.println("3.  Program 3: Branch Sales Matrix");
            System.out.println("4.  Program 4: Classroom Seat Booking");
            System.out.println("5.  Program 5: Temperature Monitoring");
            System.out.println("6.  Program 6: Shopping Cart and Checkout");
            System.out.println("7.  Program 7: Warehouse Stock Transfers");
            System.out.println("8.  Program 8: Student Performance Analyzer");
            System.out.println("9.  Program 9: Consecutive Theater Reservations");
            System.out.println("10. Program 10: Weekly Inventory and Lost Sales");
            System.out.println("0.  Exit");
            System.out.println("==========================================");

            choice = getValidInt(scanner, "Select a program (0-10): ", 0, 10);

            switch (choice) {
                case 1: runLab01(scanner); break;
                case 2: runLab02(scanner); break;
                case 3: runLab03(scanner); break;
                case 4: runLab04(scanner); break;
                case 5: runLab05(scanner); break;
                case 6: runLab06(scanner); break;
                case 7: runLab07(scanner); break;
                case 8: runLab08(scanner); break;
                case 9: runLab09(scanner); break;
                case 10: runLab10(scanner); break;
                case 0: System.out.println("Exiting program. Goodbye!"); break;
            }
        } while (choice != 0);

        scanner.close();
    }

    // Shared Input Validation Helper
    public static int getValidInt(Scanner scanner, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Invalid input. Enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
            }
        }
    }

    // =========================================================================
    // PROGRAM 1: Exam Score Statistics
    // =========================================================================
    public static void runLab01(Scanner scanner) {
        System.out.println("\n--- Program 1: Exam Score Statistics ---");
        int numStudents = getValidInt(scanner, "Enter number of students (1-50): ", 1, 50);
        int[] scores = new int[numStudents];

        for (int i = 0; i < numStudents; i++) {
            scores[i] = getValidInt(scanner, "Enter score for Student " + (i + 1) + " (0-100): ", 0, 100);
        }

        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < numStudents; i++) {
            sum += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 75) passCount++;
            else failCount++;
        }

        double average = (double) sum / numStudents;
        System.out.printf("Average Score: %.2f%n", average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score:  " + lowest);
        System.out.println("Passing: " + passCount);
        System.out.println("Failing:  " + failCount);

        System.out.print("Student(s) with highest score (" + highest + "): ");
        boolean first = true;
        for (int i = 0; i < numStudents; i++) {
            if (scores[i] == highest) {
                if (!first) System.out.print(", ");
                System.out.print("Student " + (i + 1));
                first = false;
            }
        }
        System.out.println();
    }

    // =========================================================================
    // PROGRAM 2: Store Stock Reorder Report
    // =========================================================================
    public static void runLab02(Scanner scanner) {
        System.out.println("\n--- Program 2: Store Stock Reorder Report ---");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[4];

        for (int i = 0; i < names.length; i++) {
            stock[i] = getValidInt(scanner, "Enter current stock for " + names[i] + " (0-10000): ", 0, 10000);
        }

        int totalStock = 0;
        int totalSuggestedOrder = 0;

        System.out.println("\nProduct\t\tStock\tReorder\tTarget\tStatus\t\tSuggested Order");
        for (int i = 0; i < names.length; i++) {
            totalStock += stock[i];
            int suggested = 0;
            String status = "OK";

            if (stock[i] <= reorder[i]) {
                status = "REORDER";
                suggested = target[i] - stock[i];
                if (suggested < 0) suggested = 0;
                totalSuggestedOrder += suggested;
            }

            System.out.printf("%-10s\t%d\t%d\t%d\t%-10s\t%d%n",
                    names[i], stock[i], reorder[i], target[i], status, suggested);
        }

        System.out.println("Total Units in Stock:  " + totalStock);
        System.out.println("Total Suggested Order: " + totalSuggestedOrder);
    }

    // =========================================================================
    // PROGRAM 3: Branch Sales Matrix
    // =========================================================================
    public static void runLab03(Scanner scanner) {
        System.out.println("\n--- Program 3: Branch Sales Matrix ---");
        int[][] sales = new int[3][5];

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                sales[b][d] = getValidInt(scanner,
                        "Enter sales for Branch " + (b + 1) + ", Day " + (d + 1) + " (0-1000000): ", 0, 1000000);
            }
        }

        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                branchTotals[b] += sales[b][d];
                dayTotals[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
        }

        System.out.println("\nBranch Totals:");
        int highestBranchTotal = branchTotals[0];
        for (int b = 0; b < 3; b++) {
            System.out.println("Branch " + (b + 1) + ": PHP " + branchTotals[b]);
            if (branchTotals[b] > highestBranchTotal) {
                highestBranchTotal = branchTotals[b];
            }
        }

        System.out.println("\nDay Totals:");
        for (int d = 0; d < 5; d++) {
            System.out.println("Day " + (d + 1) + ": PHP " + dayTotals[d]);
        }

        System.out.println("\nGrand Total: PHP " + grandTotal);
        System.out.print("Highest Branch Total (PHP " + highestBranchTotal + ") achieved by: ");
        boolean first = true;
        for (int b = 0; b < 3; b++) {            if (branchTotals[b] == highestBranchTotal) {
                if (!first) System.out.print(", ");
                System.out.print("Branch " + (b + 1));
                first = false;
            }
        }
        System.out.println();
    }

    // =========================================================================
    // PROGRAM 4: Classroom Seat Booking
    // =========================================================================
    public static void runLab04(Scanner scanner) {
        System.out.println("\n--- Program 4: Classroom Seat Booking ---");
        int[][] seats = new int[4][5];
        int op;

        do {
            displaySeats(seats);
            System.out.println("Available Seats: " + countAvailableSeats(seats));
            System.out.println("1. Book Seat | 2. Cancel Booking | 3. Display Matrix | 4. Exit");
            op = getValidInt(scanner, "Choose operation (1-4): ", 1, 4);
            if (op == 1 || op == 2) {
                int r = getValidInt(scanner, "Enter row (1-4): ", 1, 4) - 1;
                int c = getValidInt(scanner, "Enter column (1-5): ", 1, 5) - 1;

                if (op == 1) {
                    if (seats[r][c] == 1) {
                        System.out.println("Error: Seat is already occupied.");
                    } else {
                        seats[r][c] = 1;
                        System.out.println("Seat booked successfully.");
                    }
                } else {
                    if (seats[r][c] == 0) {
                        System.out.println("Error: Seat is already empty.");
                    } else {
                        seats[r][c] = 0;
                        System.out.println("Booking cancelled successfully.");
                    }
                }
            }
        } while (op != 4);
    }

        private static void displaySeats(int[][] seats) {
        System.out.println("\nSeat Matrix (0=Available, 1=Booked):");
        for (int r = 0; r < seats.length; r++) {
            System.out.print("Row " + (r + 1) + ": ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(seats[r][c] + " ");
            }
            System.out.println();
        }
    }

    

    private static int countAvailableSeats(int[][] seats) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    // =========================================================================
    // PROGRAM 5: Temperature Monitoring
    // =========================================================================
    public static void runLab05(Scanner scanner) {
        System.out.println("\n--- Program 5: Temperature Monitoring ---");
        int[][] temperatures = new int[3][4];

        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                temperatures[s][p] = getValidInt(scanner,
                        "Enter temp for Sensor " + (s + 1) + ", Period " + (p + 1) + " (-20 to 60): ", -20, 60);
            }
        }

        int maxTemp = temperatures[0][0];
        System.out.println("\nSensor Averages:");
        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) {
                sum += temperatures[s][p];                if (temperatures[s][p] > maxTemp) {
                    maxTemp = temperatures[s][p];
                }
            }
            System.out.printf("Sensor %d Average: %.2f C%n", (s + 1), (double) sum / 4);
        }

        System.out.println("\nHigh Temperature Alerts (> 35 C):");
        boolean anyAlert = false;
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] > 35) {
                    System.out.println("ALERT: Sensor " + (s + 1) + ", Period " + (p + 1) + " -> " + temperatures[s][p] + " C");
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) {
            System.out.println("None.");
        }

        System.out.print("\nMaximum Temperature (" + maxTemp + " C) recorded at: ");
        boolean first = true;
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] == maxTemp) {
                    if (!first) {
                        System.out.print(", ");
                    }
                    System.out.print("Sensor " + (s + 1) + " Period " + (p + 1));
                    first = false;
                }
            }
        }
        System.out.println();
    }

    // =========================================================================
    // =========================================================================
    // PROGRAM 6: Shopping Cart and Checkout
    // =========================================================================
    public static void runLab06(Scanner scanner) {
        System.out.println("\n--- Program 6: Shopping Cart and Checkout ---");
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        while (true) {
            System.out.println("\nAvailable Products:");
            for (int i = 0; i < 4; i++) {
                System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i] + " (Stock: " + (stock[i] - cart[i]) + ")");
            }

            System.out.println("Menu: 1. Add Item | 2. Remove Item | 3. View Cart | 4. Pay | 5. Cancel");
            int choice = getValidInt(scanner, "Select option (1-5): ", 1, 5);

            if (choice == 1) {
                int prod = getValidInt(scanner, "Select product (1-4): ", 1, 4) - 1;
                int avail = stock[prod] - cart[prod];
                if (avail == 0) {
                    System.out.println("Out of stock for this item.");
                } else {
                    int qty = getValidInt(scanner, "Enter quantity to add (1-" + avail + "): ", 1, avail);
                    cart[prod] += qty;
                    System.out.println("Added to cart.");
                }
            } else if (choice == 2) {
                int prod = getValidInt(scanner, "Select product to remove (1-4): ", 1, 4) - 1;
                if (cart[prod] == 0) {
                    System.out.println("Item is not in your cart.");
                } else {
                    int qty = getValidInt(scanner, "Enter quantity to remove (1-" + cart[prod] + "): ", 1, cart[prod]);
                    cart[prod] -= qty;
                    System.out.println("Removed from cart.");
                }
            } else if (choice == 3) {
                printCartSummary(names, prices, cart);
            } else if (choice == 4) {
                int subtotal = calculateSubtotal(prices, cart);
                if (subtotal == 0) {
                    System.out.println("Cannot checkout an empty cart.");
                    continue;
                }

                long subtotalCentavos = subtotal * 100L;
                long discountCentavos = 0;
                if (subtotal >= 1000) {
                    discountCentavos = (subtotalCentavos * 10 + 50) / 100;
                }
                long finalCentavos = subtotalCentavos - discountCentavos;

                System.out.printf("Subtotal: PHP %.2f%n", subtotalCentavos / 100.0);
                System.out.printf("Discount: PHP %.2f%n", discountCentavos / 100.0);                System.out.printf("Total Due: PHP %.2f%n", finalCentavos / 100.0);

                int cashPesos = getValidInt(scanner, "Enter cash payment in whole pesos: ", 0, 10000000);
                long cashCentavos = cashPesos * 100L;

                if (cashCentavos < finalCentavos) {
                    System.out.println("Insufficient payment. Checkout aborted; cart and stock unchanged.");
                } else {
                    for (int i = 0; i < 4; i++) {
                        stock[i] -= cart[i];
                    }

                    System.out.println("\n=== RECEIPT ===");
                    printCartSummary(names, prices, cart);
                    System.out.printf("Subtotal: PHP %.2f%n", subtotalCentavos / 100.0);
                    System.out.printf("Discount: PHP %.2f%n", discountCentavos / 100.0);
                    System.out.printf("Total:    PHP %.2f%n", finalCentavos / 100.0);
                    System.out.printf("Cash:     PHP %.2f%n", cashCentavos / 100.0);
                    System.out.printf("Change:   PHP %.2f%n", (cashCentavos - finalCentavos) / 100.0);
                    System.out.println("Thank you for shopping!");
                    break;
                }
            } else if (choice == 5) {
                System.out.println("Sale cancelled. Stock unchanged.");
                break;
            }
        }
    }

    private static int calculateSubtotal(int[] prices, int[] cart) {
        int sum = 0;
        for (int i = 0; i < prices.length; i++) {
            sum += prices[i] * cart[i];
        }
        return sum;
    }

    private static void printCartSummary(String[] names, int[] prices, int[] cart) {
        System.out.println("--- Current Cart ---");
        boolean empty = true;
        for (int i = 0; i < names.length; i++) {
            if (cart[i] > 0) {
                System.out.println(names[i] + " x" + cart[i] + " = PHP " + (prices[i] * cart[i]));
                empty = false;
            }
        }
        if (empty) {
            System.out.println("(Cart is empty)");
        }
    }
    // =========================================================================
    // =========================================================================
    // PROGRAM 7: Warehouse Stock Transfers
    // =========================================================================
    public static void runLab07(Scanner scanner) {
        System.out.println("\n--- Program 7: Warehouse Stock Transfers ---");
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int historyCount = 0;

        displayWarehouseStock(stock);

        while (true) {
            System.out.println("\n1. Transfer Stock | 2. Display Stock | 3. Show History | 4. Exit");
            int op = getValidInt(scanner, "Select operation (1-4): ", 1, 4);

            if (op == 1) {
                if (historyCount >= 50) {
                    System.out.println("Error: History log is full (50 transfers max). Transfer rejected.");
                    continue;
                }

                int src = getValidInt(scanner, "Source warehouse (1-3): ", 1, 3) - 1;
                int dest = getValidInt(scanner, "Destination warehouse (1-3): ", 1, 3) - 1;
                int prod = getValidInt(scanner, "Product (1-4): ", 1, 4) - 1;
                int qty = getValidInt(scanner, "Quantity to transfer (1-1000): ", 1, 1000);

                if (src == dest) {
                    System.out.println("Error: Source and destination warehouses must be different.");
                } else if (qty > stock[src][prod]) {
                    System.out.println("Error: Insufficient stock in source warehouse.");
                } else if (stock[dest][prod] + qty > 1000) {
                    System.out.println("Error: Destination warehouse capacity (1000) exceeded.");
                } else {
                    stock[src][prod] -= qty;
                    stock[dest][prod] += qty;

                    history[historyCount][0] = src + 1;
                    history[historyCount][1] = dest + 1;
                    history[historyCount][2] = prod + 1;                    history[historyCount][3] = qty;
                    historyCount++;

                    System.out.println("Transfer successful!");
                    displayWarehouseStock(stock);
                }
            } else if (op == 2) {
                displayWarehouseStock(stock);
            } else if (op == 3) {
                System.out.println("\n--- Transfer History ---");
                if (historyCount == 0) {
                    System.out.println("No transfers recorded.");
                } else {
                    for (int i = 0; i < historyCount; i++) {
                        System.out.printf("#%d: Warehouse %d -> Warehouse %d | Product %d | Qty: %d%n",
                                (i + 1), history[i][0], history[i][1], history[i][2], history[i][3]);
                    }
                }
            } else {
                break;
            }
        }
    }

    private static void displayWarehouseStock(int[][] stock) {
        System.out.println("\nWarehouse Stock Matrix:");
        int[] prodTotals = new int[4];

        for (int w = 0; w < 3; w++) {
            System.out.print("Warehouse " + (w + 1) + ": ");
            for (int p = 0; p < 4; p++) {
                System.out.printf("%4d ", stock[w][p]);
                prodTotals[p] += stock[w][p];
            }
            System.out.println();
        }

        System.out.print("Prod Totals: ");
        for (int p = 0; p < 4; p++) {
            System.out.printf("%4d ", prodTotals[p]);
        }
        System.out.println();
    }
    // =========================================================================
    // =========================================================================
    // PROGRAM 8: Student Performance Analyzer
    // =========================================================================
    public static void runLab08(Scanner scanner) {
        System.out.println("\n--- Program 8: Student Performance Analyzer ---");
        int n = getValidInt(scanner, "Enter number of students (2-10): ", 2, 10);
        int[][] marks = new int[n][4];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        int[] order = new int[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
            int sum = 0;
            boolean allAtLeast60 = true;

            for (int s = 0; s < 4; s++) {
                marks[i][s] = getValidInt(scanner,
                        "Student " + (i + 1) + " Subject " + (s + 1) + " score (0-100): ", 0, 100);
                sum += marks[i][s];
                if (marks[i][s] < 60) {
                    allAtLeast60 = false;
                }
            }

            average[i] = sum / 4.0;
            qualified[i] = (average[i] >= 75.0 && allAtLeast60);
        }

        // Subject averages
        double[] subjAvg = new double[4];
        double lowestSubjAvg = 101.0;

        System.out.println("\nSubject Averages:");
        for (int s = 0; s < 4; s++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += marks[i][s];
            }
            subjAvg[s] = (double) sum / n;
            System.out.printf("Subject %d: %.2f%n", (s + 1), subjAvg[s]);            if (subjAvg[s] < lowestSubjAvg) {
                lowestSubjAvg = subjAvg[s];
            }
        }

        System.out.print("Subject(s) with lowest average (" + String.format("%.2f", lowestSubjAvg) + "): ");
        boolean first = true;
        for (int s = 0; s < 4; s++) {
            if (Math.abs(subjAvg[s] - lowestSubjAvg) < 1e-9) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Subject " + (s + 1));
                first = false;
            }
        }
        System.out.println();

        // Manual Bubble Sort on index array order descending by average
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (average[order[j]] < average[order[j + 1]]) {
                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }
        }

        System.out.println("\nStudent Rankings:");
        int rank = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && Math.abs(average[order[i]] - average[order[i - 1]]) > 1e-9) {
                rank = i + 1;
            }
            int idx = order[i];
            System.out.printf("Rank %d: Student %d | Avg: %.2f | Status: %s%n",
                    rank, (idx + 1), average[idx], (qualified[idx] ? "Qualified" : "Not Qualified"));
        }
    }
    // =========================================================================
    // =========================================================================
    // PROGRAM 9: Consecutive Theater Reservations
    // =========================================================================
    public static void runLab09(Scanner scanner) {
        System.out.println("\n--- Program 9: Consecutive Theater Reservations ---");
        int[][] seats = new int[5][8];
        int nextBookingId = 1;

        while (true) {
            System.out.println("\n1. Book Group | 2. Cancel Booking ID | 3. Display Seats | 4. Exit");
            int op = getValidInt(scanner, "Select operation (1-4): ", 1, 4);

            if (op == 1) {
                int groupSize = getValidInt(scanner, "Enter group size (1-8): ", 1, 8);
                boolean booked = false;

                for (int r = 0; r < 5 && !booked; r++) {
                    int consecutive = 0;
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == 0) {
                            consecutive++;
                            if (consecutive == groupSize) {
                                int startCol = c - groupSize + 1;
                                for (int k = startCol; k <= c; k++) {
                                    seats[r][k] = nextBookingId;
                                }
                                System.out.println("Booked! Assigned Booking ID: " + nextBookingId +
                                        " (Row " + (r + 1) + ", Seats " + (startCol + 1) + "-" + (c + 1) + ")");
                                nextBookingId++;
                                booked = true;
                                break;
                            }
                        } else {
                            consecutive = 0;
                        }
                    }
                }

                if (!booked) {
                    System.out.println("No contiguous block of " + groupSize + " seats available.");
                }
            } else if (op == 2) {                int id = getValidInt(scanner, "Enter Booking ID to cancel: ", 1, 100000);
                int freed = 0;

                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == id) {
                            seats[r][c] = 0;
                            freed++;
                        }
                    }
                }

                if (freed == 0) {
                    System.out.println("Error: Booking ID not found or already cancelled.");
                } else {
                    System.out.println("Cancelled Booking ID " + id + ". Freed " + freed + " seat(s).");
                }
            } else if (op == 3) {
                System.out.println("\nTheater Seating (0=Available, >0=Booking ID):");
                int avail = 0;

                for (int r = 0; r < 5; r++) {
                    System.out.print("Row " + (r + 1) + ": ");
                    for (int c = 0; c < 8; c++) {
                        System.out.printf("%2d ", seats[r][c]);
                        if (seats[r][c] == 0) {
                            avail++;
                        }
                    }
                    System.out.println();
                }
                System.out.println("Available Seats: " + avail);
            } else {
                break;
            }
        }
    }
    // =========================================================================
    // PROGRAM 10: Weekly Inventory and Lost Sales
    // =========================================================================
    public static void runLab10(Scanner scanner) {
        System.out.println("\n--- Program 10: Weekly Inventory and Lost Sales ---");
        int[] openingStock = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};
        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];

        for (int d = 0; d < 7; d++) {
            System.out.println("\n--- Day " + (d + 1) + " ---");
            for (int p = 0; p < 3; p++) {
                received[p][d] = getValidInt(scanner, "Product " + (p + 1) + " delivery received (0-1000): ", 0, 1000);
                demand[p][d] = getValidInt(scanner, "Product " + (p + 1) + " customer demand (0-1000): ", 0, 1000);

                int available = stock[p] + received[p][d];
                int actualSold = Math.min(demand[p][d], available);
                sold[p][d] = actualSold;
                stock[p] = available - actualSold;
                closing[p][d] = stock[p];
            }
        }

        System.out.println("\n=== WEEKLY PRODUCT REPORT ===");
        for (int p = 0; p < 3; p++) {
            int totalRec = 0, totalSold = 0, totalLost = 0;
            for (int d = 0; d < 7; d++) {
                totalRec += received[p][d];
                totalSold += sold[p][d];
                totalLost += (demand[p][d] - sold[p][d]);
            }

            int revenue = totalSold * price[p];
            boolean verified = (openingStock[p] + totalRec - totalSold == stock[p]);
            String alert = (stock[p] <= reorder[p]) ? "LOW STOCK ALERT" : "OK";

            System.out.printf("Product %d: Sold=%d | Lost=%d | Revenue=PHP %d | Final Stock=%d (%s) | Verified=%b%n",
                    (p + 1), totalSold, totalLost, revenue, stock[p], alert, verified);
        }

        System.out.println("\n=== DAILY REVENUE REPORT ===");
        int[] dayRev = new int[7];
        int maxDayRev = 0;

        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                dayRev[d] += sold[p][d] * price[p];
            }
            System.out.println("Day " + (d + 1) + " Revenue: PHP " + dayRev[d]);
            if (dayRev[d] > maxDayRev) {
                maxDayRev = dayRev[d];
            }
        }

        System.out.print("Highest Revenue Day(s) (PHP " + maxDayRev + "): ");
        boolean first = true;
        for (int d = 0; d < 7; d++) {
            if (dayRev[d] == maxDayRev) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Day " + (d + 1));
                first = false;
            }
        }
        System.out.println();
    }
}


