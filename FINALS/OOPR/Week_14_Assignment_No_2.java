import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 2 rows x 6 columns = 12 total input values
        int[][] numbers = new int[2][6];
        int count = 0;

        System.out.println("Enter 12 numbers:");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 6; c++) {
                numbers[r][c] = scanner.nextInt();
            }
        }

        System.out.print("Enter a number to search: ");
        int target = scanner.nextInt();

        // Search the 2D array and count occurrences
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 6; c++) {
                if (numbers[r][c] == target) {
                    count++;
                }
            }
        }

        System.out.println("Occurrence/s: " + count);
        
        scanner.close();
    }
}
