/*
 * Activity 3.3.3 – Standard 2D Array Algorithms
 * Applying 1D Array Algorithms to 2D Arrays
 *
 * This file contains:
 * - Step 2: Numbers2D algorithms (sum, average, min, max, count negatives)
 * - Step 4: Names2D algorithms (duplicates, consecutive pairs, reverse, shifts)
 * - All standard 2D array algorithm implementations
 *
 * Each numbered section matches the assignment questions exactly.
 */

//Image Modifier FRQ
//Part A
/** Returns the plot with the highest yield for a given crop type.
 *  If no plot exists with crop type c, returns null.
 */
public Plot getHighestYield(String c)
{
    Plot best = null;
    int bestYield = -1;   // safe even if yields could be 0

    for (int row = 0; row < farmPlots.length; row++)
    {
        for (int col = 0; col < farmPlots[0].length; col++)
        {
            Plot p = farmPlots[row][col];
            if (p.getCropType().equals(c) && p.getCropYield() > bestYield)
            {
                best = p;
                bestYield = p.getCropYield();
            }
        }
    }

    return best;
}

//Part B
/** Returns true if all plots in a given column contain the same crop type. */
public boolean sameCrop(int col)
{
    String crop = farmPlots[0][col].getCropType();

    for (int row = 1; row < farmPlots.length; row++)
    {
        if (!farmPlots[row][col].getCropType().equals(crop))
        {
            return false;
        }
    }

    return true;
}


public class Activity333_2DArrayAlgorithms {

    public static void main(String[] args) {

        /* =========================================================
         * STEP 2: NUMBERS2D ALGORITHMS
         * =========================================================
         */

        System.out.println("=== STEP 2: Numbers2D Algorithms ===\n");

        Numbers2D numbers = new Numbers2D();
        numbers.displayArray();

        System.out.println("\nSum of all elements: " + numbers.sum());
        System.out.println("Average of all elements: " + numbers.average());
        System.out.println("Minimum value: " + numbers.minimum());
        System.out.println("Maximum value: " + numbers.maximum());
        System.out.println("Count of negative values: " + numbers.countNegatives());

        /* =========================================================
         * STEP 4: NAMES2D ALGORITHMS
         * =========================================================
         */

        System.out.println("\n\n=== STEP 4: Names2D Algorithms ===\n");

        Names2D names = new Names2D();
        names.displayArray();

        System.out.println("\nHas duplicate names: " + names.hasDuplicates());

        System.out.println("\nConsecutive pairs in each row:");
        names.printConsecutivePairs();

        System.out.println("\nReversing second column...");
        names.reverseSecondColumn();
        names.displayArray();

        System.out.println("\nShifting first name in first row to last position...");
        names.shiftFirstRowRight();
        names.displayArray();

        System.out.println("\nShifting first row, first column down to last row...");
        names.shiftFirstColumnDown();
        names.displayArray();

        /* =========================================================
         * SUMMARY OF 2D ARRAY ALGORITHMS
         * =========================================================
         *
         * Standard algorithms that can be applied to 2D arrays:
         *
         * 1. Sum, Average, Min, Max - Calculate for entire array,
         *    specific row, column, or subsection
         *
         * 2. Count with Property - Count elements meeting a condition
         *    (e.g., negative numbers, specific values)
         *
         * 3. Find Duplicates - Check for duplicate elements in array,
         *    row, column, or subsection
         *
         * 4. Consecutive Pairs - Access and process pairs of adjacent
         *    elements in rows or columns
         *
         * 5. Reverse - Reverse order of elements in a row or column
         *
         * 6. Shift/Rotate - Move elements left/right in rows or
         *    up/down in columns
         *
         * Key Insight: All 1D array algorithms can be adapted for
         * 2D arrays by applying them to individual rows, columns,
         * or the entire flattened array.
         */
    }
}

/* ===================== NUMBERS2D CLASS ===================== */

class Numbers2D {
    private int[][] numbers;

    /**
     * Constructor initializes a 2D array with sample data
     */
    public Numbers2D() {
        numbers = new int[][] {
            {45, -23, 67, 12, 89},
            {-15, 34, -8, 56, 23},
            {78, -42, 91, -7, 33},
            {-19, 64, 28, -51, 17}
        };
    }

    /**
     * Displays the 2D array in grid format
     */
    public void displayArray() {
        System.out.println("Numbers2D Array:");
        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                System.out.printf("%5d ", numbers[row][col]);
            }
            System.out.println();
        }
    }

    /**
     * Returns the sum of all elements in the 2D array
     * Algorithm: Nested loop traversal with accumulator
     * @return sum of all elements
     */
    public int sum() {
        int total = 0;
        // Traverse each row
        for (int row = 0; row < numbers.length; row++) {
            // Traverse each column in the row
            for (int col = 0; col < numbers[row].length; col++) {
                total += numbers[row][col];
            }
        }
        return total;
    }

    /**
     * Returns the average of all elements in the 2D array
     * Algorithm: Calculate sum, then divide by total count
     * @return average of all elements
     */
    public double average() {
        int total = sum();
        int count = 0;

        // Count total number of elements
        for (int row = 0; row < numbers.length; row++) {
            count += numbers[row].length;
        }

        return (double) total / count;
    }

    /**
     * Returns the minimum value in the 2D array
     * Algorithm: Initialize with first element, compare all others
     * @return minimum value
     */
    public int minimum() {
        // Initialize with first element
        int min = numbers[0][0];

        // Traverse entire array
        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                if (numbers[row][col] < min) {
                    min = numbers[row][col];
                }
            }
        }

        return min;
    }

    /**
     * Returns the maximum value in the 2D array
     * Algorithm: Initialize with first element, compare all others
     * @return maximum value
     */
    public int maximum() {
        // Initialize with first element
        int max = numbers[0][0];

        // Traverse entire array
        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                if (numbers[row][col] > max) {
                    max = numbers[row][col];
                }
            }
        }

        return max;
    }

    /**
     * Counts the number of negative values in the 2D array
     * Algorithm: Traverse array with counter for elements meeting condition
     * @return count of negative values
     */
    public int countNegatives() {
        int count = 0;

        // Traverse entire array
        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                if (numbers[row][col] < 0) {
                    count++;
                }
            }
        }

        return count;
    }
}

/* ===================== NAMES2D CLASS ===================== */

class Names2D {
    private String[][] names;

    /**
     * Constructor initializes a 2D array with sample names
     */
    public Names2D() {
        names = new String[][] {
            {"Alice", "Bob", "Charlie", "Diana"},
            {"Eve", "Frank", "Grace", "Henry"},
            {"Ivy", "Jack", "Kate", "Liam"},
            {"Mia", "Noah", "Olivia", "Pete"}
        };
    }

    /**
     * Displays the 2D array in grid format
     */
    public void displayArray() {
        System.out.println("Names2D Array:");
        for (int row = 0; row < names.length; row++) {
            for (int col = 0; col < names[row].length; col++) {
                System.out.printf("%-10s ", names[row][col]);
            }
            System.out.println();
        }
    }

    /**
     * Determines if there are any duplicate names in the 2D array
     * Algorithm: Compare each element with all other elements
     * @return true if duplicates exist, false otherwise
     */
    public boolean hasDuplicates() {
        // Outer loops for first element
        for (int row1 = 0; row1 < names.length; row1++) {
            for (int col1 = 0; col1 < names[row1].length; col1++) {

                // Inner loops for comparison element
                for (int row2 = 0; row2 < names.length; row2++) {
                    for (int col2 = 0; col2 < names[row2].length; col2++) {

                        // Skip comparing element with itself
                        if (row1 == row2 && col1 == col2) {
                            continue;
                        }

                        // Check if names are equal
                        if (names[row1][col1].equals(names[row2][col2])) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Prints all consecutive pairs of elements in each row
     * Algorithm: For each row, access elements at i and i+1
     */
    public void printConsecutivePairs() {
        for (int row = 0; row < names.length; row++) {
            System.out.print("Row " + row + ": ");

            // Stop before last element (no pair after it)
            for (int col = 0; col < names[row].length - 1; col++) {
                System.out.print("(" + names[row][col] + ", " + names[row][col + 1] + ") ");
            }
            System.out.println();
        }
    }

    /**
     * Reverses the order of elements in the second column (index 1)
     * Algorithm: Swap elements from top and bottom, working toward middle
     */
    public void reverseSecondColumn() {
        int col = 1;  // Second column
        int top = 0;
        int bottom = names.length - 1;

        // Swap elements from both ends toward middle
        while (top < bottom) {
            String temp = names[top][col];
            names[top][col] = names[bottom][col];
            names[bottom][col] = temp;

            top++;
            bottom--;
        }
    }

    /**
     * Shifts the first name in the first row to the last position in that row
     * Algorithm: Save first element, shift all left, place saved at end
     */
    public void shiftFirstRowRight() {
        int row = 0;  // First row

        // Save the first element
        String temp = names[row][0];

        // Shift all elements left by one position
        for (int col = 0; col < names[row].length - 1; col++) {
            names[row][col] = names[row][col + 1];
        }

        // Place saved element at the end
        names[row][names[row].length - 1] = temp;
    }

    /**
     * Shifts the element in the first row, first column down to the last row
     * Algorithm: Save first element, shift all up, place saved at bottom
     */
    public void shiftFirstColumnDown() {
        int col = 0;  // First column

        // Save the first element (top of column)
        String temp = names[0][col];

        // Shift all elements up by one position
        for (int row = 0; row < names.length - 1; row++) {
            names[row][col] = names[row + 1][col];
        }

        // Place saved element at the bottom
        names[names.length - 1][col] = temp;
    }

    /**
     * BONUS: Shifts an entire row right (rotate)
     * Algorithm: Save last element, shift all right, place saved at start
     */
    public void rotateRowRight(int row) {
        // Save the last element
        String temp = names[row][names[row].length - 1];

        // Shift all elements right by one position
        for (int col = names[row].length - 1; col > 0; col--) {
            names[row][col] = names[row][col - 1];
        }

        // Place saved element at the beginning
        names[row][0] = temp;
    }

    /**
     * BONUS: Shifts an entire column down (rotate)
     * Algorithm: Save last element, shift all down, place saved at top
     */
    public void rotateColumnDown(int col) {
        // Save the last element (bottom of column)
        String temp = names[names.length - 1][col];

        // Shift all elements down by one position
        for (int row = names.length - 1; row > 0; row--) {
            names[row][col] = names[row - 1][col];
        }

        // Place saved element at the top
        names[0][col] = temp;
    }
}

/* ===================== ALGORITHM PATTERNS =====================
 *
 * 1. TRAVERSAL PATTERN (for sum, average, count):
 *    for (int row = 0; row < array.length; row++)
 *        for (int col = 0; col < array[row].length; col++)
 *            // Process array[row][col]
 *
 * 2. COMPARISON PATTERN (for min, max, duplicates):
 *    Initialize with first element or use nested comparison loops
 *    Compare each element with target value
 *
 * 3. CONSECUTIVE PAIRS PATTERN:
 *    Loop to length - 1, access element[i] and element[i+1]
 *
 * 4. REVERSE PATTERN:
 *    Use two pointers (start and end), swap and move toward middle
 *    while (start < end) { swap; start++; end--; }
 *
 * 5. SHIFT/ROTATE PATTERN:
 *    Save element to be moved
 *    Shift all other elements in direction
 *    Place saved element in target position
 *
 * 6. ROW-SPECIFIC ALGORITHM:
 *    Fix row index, vary column index
 *    for (int col = 0; col < array[row].length; col++)
 *
 * 7. COLUMN-SPECIFIC ALGORITHM:
 *    Fix column index, vary row index
 *    for (int row = 0; row < array.length; row++)
 */
