public class GetLoopy {
    public static void main(String[] args) {

        // Task 1: Count up by 1 from 0 to 30 [cite: 78]
        System.out.println("--- Task 1 ---");
        for (int i = 0; i <= 30; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 2: Count down by 1 from 30 to 0 [cite: 81]
        System.out.println("--- Task 2 ---");
        for (int i = 30; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 3: Count up by 3 from 0 to 18 [cite: 84]
        System.out.println("--- Task 3 ---");
        for (int i = 0; i <= 18; i += 3) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 4: Count down by 2 from 10 to 0 [cite: 87]
        System.out.println("--- Task 4 ---");
        for (int i = 10; i >= 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 5: Nested loop for an increasing star triangle [cite: 94]
        System.out.println("--- Task 5 ---");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println(); // Moves to the next line
        }
        System.out.println();

        // Task 6: Nested loop for a decreasing star triangle [cite: 102]
        System.out.println("--- Task 6 ---");
        for (int row = 5; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // Task 7: Nested loop for a 5x5 square of stars [cite: 110]
        System.out.println("--- Task 7 ---");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}