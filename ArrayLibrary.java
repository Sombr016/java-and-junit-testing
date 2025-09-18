
/**
 * ArrayLibrary.java.
 * @author Jacob Kilcrease.
 * @version 2024.01.31.
 */
public class ArrayLibrary
{

    //~ Public Methods ........................................................
    // ----------------------------------------------------------
    /** .
     * Checks if an array is empty or null.
     *
     * @param arr int array that is being checked if it is empty or not.
     * @return if the array is empty or null or not (true or false).
     */
    public static boolean isEmptyOrNull(int arr[])
    {
        try {
            return arr.length == 0;
        } catch (NullPointerException e) {
            return true;
        }

    }

    // ----------------------------------------------------------
    /** .
     * Retrieve the largest value in the array or -1 if the array is either
     * empty or null.
     *
     * @param arr int array that we are searching the largest value of.
     *
     * @return the largest value in the array. -1 if the array is empty or null.
     */
    static int findLargest(int arr[])
    {
        if (isEmptyOrNull(arr)) {
            return -1;
        }

        int largest = arr[0];
        int largestIndex = 0;
        int count = 0;
        for (int i : arr) {

            if (largest < i) {
                largest = i;
                largestIndex = count;
            }
            count++;
        }
        return largestIndex;
    }

    // ----------------------------------------------------------
    /** .
     * Retrieve the smallest value in the array or -1 if the array is either
     * empty or null.
     *
     * @param arr int array that we are searching the smallest value of.
     *
     * @return the smallest value in the array. -1 if the array is empty or
     * null.
     */
    static int findSmallest(int arr[])
    {
        if (isEmptyOrNull(arr)) {
            return -1;
        }

        int smallest = arr[0];
        int smallestIndex = 0;
        int count = 0;
        for (int i : arr) {

            if (smallest > i) {
                smallest = i;
                smallestIndex = count;
            }
            count++;
        }
        return smallestIndex;
    }

    // ----------------------------------------------------------
    /** .
     * Searches for a value of x in the array and returns true if it is found or
     * false if x is not found or if the array is empty or null.
     *
     * @param x int value we are searching for in array arr.
     * @param arr int array that we are searching for x in.
     *
     * @return true if x is found in the array. false if x is not found or the
     * array is empty or null.
     */
    static boolean isContained(int arr[], int x)
    {
        if (isEmptyOrNull(arr)) {
            return false;
        }

        for (int i : arr) {
            if (i == x) {
                return true;
            }
        }

        return false;
    }

    // ----------------------------------------------------------
    /** .
     * Returns true if the value x is found multiple times in the array or false
     * if x does not appear multiple times or if the array is empty or null.
     *
     * @param x int value we are searching for in array arr.
     * @param arr int array that we are searching if it has multiple values of
     * x.
     *
     * @return true if x is found multiple times in the array. false if x does
     * not appear multiple times or if the array is
     * empty or null.
     */
    static boolean appearsMultipleTimes(int arr[], int x)
    {
        if (isEmptyOrNull(arr)) {
            return false;
        }

        int count = 0;

        for (int i : arr) {
            if (i == x) {
                count++;
            }
        }

        return count > 1;
    }

    // ----------------------------------------------------------
    /** .
     * Returns true if the array has any duplicate values or false if the array
     * has no duplicates or if the array is empty or null.
     *
     * @param arr int array that is being searched if it has duplicates.
     *
     * @return true if the array has any duplicate values. false if the array
     * has no duplicates or if the array is empty or
     * null.
     */
    static boolean hasDuplicates(int arr[])
    {
        if (isEmptyOrNull(arr)) {
            return false;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }

        return false;
    }

    // ----------------------------------------------------------
    /** .
     * Returns the sum of all values in the array or 0 if the array is either
     * empty or null.
     *
     * @param arr int array containing the values that are being added.
     *
     * @return the sum of all values in the array. 0 if the array is either
     * empty or null.
     */
    static int sumAll(int arr[])
    {
        if (isEmptyOrNull(arr)) {
            return 0;
        }

        int sum = 0;

        for (int i : arr) {
            sum += i;
        }

        return sum;
    }

    // ----------------------------------------------------------
    /** .
     * Returns the average of all values in the array or Double.NaN if the array
     * is either empty or null.
     *
     * @param arr int array containing the values that are being averaged.
     *
     * @return the average of all values in the array. Double.NaN if the array
     * is either empty or null.
     */
    static double average(int arr[])
    {
        if (isEmptyOrNull(arr)) {
            return Double.NaN;
        }

        double sum = sumAll(arr);

        return sum / arr.length;
    }
}
