import java.util.Scanner;

public class DataAnalysisApp {

    // Method to sort array manually using Bubble Sort
    public static void sortArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // ---------- Single Dimensional Array ----------
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            int[] arr = new int[n];

            System.out.println("Enter " + n + " elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int sum = 0;
            int max = arr[0];
            int min = arr[0];

            for (int i = 0; i < n; i++) {
                sum += arr[i];
                if (arr[i] > max)
                    max = arr[i];
                if (arr[i] < min)
                    min = arr[i];
            }

            double average = (double) sum / n;

            sortArray(arr);

            System.out.println("\n--- Single Dimensional Array Results ---");
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + average);
            System.out.println("Maximum: " + max);
            System.out.println("Minimum: " + min);

            System.out.print("Sorted Array: ");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }

            // ---------- Multi Dimensional Array ----------
            System.out.print("\n\nEnter number of rows for 2D array: ");
            int rows = sc.nextInt();
            System.out.print("Enter number of columns for 2D array: ");
            int cols = sc.nextInt();

            int[][] matrix = new int[rows][cols];

            System.out.println("Enter elements of 2D array:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            System.out.println("\n--- Multi Dimensional Array ---");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds!");
        } catch (Exception e) {
            System.out.println("Invalid input!");
        } finally {
            sc.close();
        }
    }
}
