import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Take array size input
        System.out.print("Enter the size of the array (n): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Exiting.");
            return;
        }
        int n = sc.nextInt();

        // 2. Initialize the Source Array and the Fenwick Tree
        int[] a = new int[n + 1]; // 1-based indexing
        FenwickTree ft = new FenwickTree(n);

        // 3. Input elements and build the tree
        System.out.println("Enter " + n + " integer elements:");
        for (int i = 1; i <= n; i++) {
            System.out.print("Element " + i + ": ");
            if (sc.hasNextInt()) {
                a[i] = sc.nextInt();
                // Add the initial value to the tree
                ft.update(i, a[i]);
            } else {
                System.out.println("Invalid input. Using 0.");
                sc.next(); // Skip invalid
                a[i] = 0;
            }
        }

        // 4. Process Queries
        System.out.print("\nEnter the number of queries (q): ");
        if (!sc.hasNextInt()) return;
        int q = sc.nextInt();

        int queryCount = 1;
        while (q-- > 0) {
            System.out.println("\n--- Query " + queryCount++ + " ---");
            System.out.println("1: Range Sum Query");
            System.out.println("2: Update/Replace Value");
            System.out.print("Enter type: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid query input. Skipping.");
                sc.next();
                continue;
            }
            int typeOfQuery = sc.nextInt();

            if (typeOfQuery == 1) {
                System.out.print("Enter range L and R (1-based): ");
                int L = sc.nextInt();
                int R = sc.nextInt();

                // Formula: sum(1 to R) - sum(1 to L-1)
                int ans = ft.query(R) - ft.query(L - 1);
                System.out.println(">> Result: Sum of range [" + L + ", " + R + "] is: " + ans);

            } else if (typeOfQuery == 2) {
                // --- Update / Replace Query ---
                System.out.print("Enter index to update and new value: ");
                int id = sc.nextInt();
                int val = sc.nextInt();

                int oldValue = a[id];

                ft.update(id, -a[id]);

                a[id] = val;

                ft.update(id, a[id]);

                System.out.println(">> Updated index " + id + ": Changed " + oldValue + " to " + val);
            } else {
                System.out.println("Invalid query type selected.");
            }
        }
        sc.close();
        System.out.println("\nProcessing complete.");
    }
}