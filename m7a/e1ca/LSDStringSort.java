

public class LSDStringSort {

    // LSD radix sort for fixed-length strings
    public static void sort(String[] a, int w) {
        int N = a.length;
        int R = 256; // extended ASCII
        String[] aux = new String[N];

        for (int d = w - 1; d >= 0; d--) {
            int[] count = new int[R + 1];

            // Step 1: Compute frequency counts
            for (int i = 0; i < N; i++) {
                count[a[i].charAt(d) + 1]++;
            }

            // Step 2: Transform counts to indices
            for (int r = 0; r < R; r++) {
                count[r + 1] += count[r];
            }

            // Step 3: Distribute the records
            for (int i = 0; i < N; i++) {
                aux[count[a[i].charAt(d)]++] = a[i];
            }

            // Step 4: Copy back
            for (int i = 0; i < N; i++) {
                a[i] = aux[i];
            }

            // Optional: print intermediate steps
            System.out.println("After sorting by char at position " + d + ":");
            for (String s : a) {
                System.out.print(s + " ");
            }
            System.out.println("\n");
        }
    }
}