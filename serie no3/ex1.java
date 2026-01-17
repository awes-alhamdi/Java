import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex1 {
    private static List<List<Integer>> table = new ArrayList<>();

    public static void main(String[] args) {
        int n = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of the square:");
        n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            List<Integer> row = new ArrayList<>();
            table.add(row);
            for (int j = 0; j < n; j++) {
                System.out.print("Enter element at (" + i + "," + j + "): ");
                int element = scanner.nextInt();
                row.add(element);
            }
        }

        for (int i = 0; i < n; i++) {
            int sumCol = 0;
            for (int j = 0; j < n; j++) {
                sumCol += table.get(i).get(j);
                if (j == n - 1) {
                    System.out.println("Sum of column " + (i + 1) + ": " + sumCol);
                }
            }
        }

        for (int j = 0; j < n; j++) {
            int sumRow = 0;
            for (int i = 0; i < n; i++) {
                sumRow += table.get(i).get(j);
                if (i == n - 1) { 
                    System.out.println("Sum of row " + (j + 1) + ": " + sumRow);
                }
            }
        }
    }
}