public class Ex13 {
    /**
     * Finds the single element in an array where every other element appears twice using binary search.
     * Time complexity: O(log n) because the function uses binary search.
     * Space complexity: O(1) because only 3 integer variables are used.
     *
     * @param a an array of integers where every element appears twice except for one element which appears once
     * @return the single element that appears only once in the array
     */
    public static int findSingle(int[] a) {
        int low = 0;
        int high = a.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (mid % 2 == 1) // if at an even index
                mid--;
            if (a[mid] == a[mid + 1])
                low = mid + 2;
            else
                high = mid;
        }
        return a[low];
    }

    /**
     * Calculates the total volume of water that can be trapped between the parts of a tool after it rains.
     * Time complexity: O(n) Because the function goes through the array once.
     * Space complexity: o(1) because only 5 integer variables are used.
     *
     * @param heights - an array of integers representing the heights of the parts of the tool.
     * @return the total volume of water that can be trapped between the parts of the tool after it rains.
     */
    public static int waterVolume(int[] heights) {
        int volume = 0;
        int rightMax = heights[heights.length - 1];
        int leftMax = heights[0];
        int right = heights.length - 1;
        int left = 0;
        while (left < right) {
            if (heights[left] < heights[right]) {
                if (leftMax > heights[left]) // if slot contains water
                    volume += leftMax - heights[left];
                if (heights[left] > leftMax)
                    leftMax = heights[left];
                left++;
            } else {
                if (rightMax > heights[right]) // if slot contains water
                    volume += rightMax - heights[right];
                if (heights[right] > rightMax)
                    rightMax = heights[right];
                right--;
            }
        }

        return volume;
    }

    /**
     * Finds the password contained in the Password instance p by trying all possible combinations of characters until it finds the correct one.
     *
     * @param p      an instance of the Password class, which contains the password that we want to find.
     * @param length the length of the password that we want to find.
     * @return the password that we want to find, which is the same as the password contained in the Password instance p.
     */
    public static String findPassword(Password p, int length) {
        return findPassword(p, length, "", 'a');
    }

    /**
     * Counts the number of connected regions of true values in a boolean matrix. A region is defined as a group of adjacent true values (horizontally or vertically).
     *
     * @param mat a boolean matrix where we want to count the number of connected regions of true values.
     * @return the number of connected regions of true values in the boolean matrix mat.
     */
    public static int cntTrueReg(boolean[][] mat) {
        return cntTrueReg(mat, 0, 0, 0);
    }

    private static int cntTrueReg(boolean[][] mat, int x, int y, int currentAmount) {
        if (x >= mat.length || y >= mat[0].length) // if we have reached the end of the matrix, we return the current count of regions
            return currentAmount;

        if (mat[x][y]) { // if we have found a true value, we have found a new region, so we increment the count and destroy the current region so that we don't count it again
            currentAmount++;
            destroyTrue(mat, x, y); // destroy the current region so that we don't count it again
        }

        if (x == mat.length - 1) // if we have reached the end of the current row, we move to the next row and start from the first column
            return cntTrueReg(mat, 0, y + 1, currentAmount);
        return cntTrueReg(mat, x + 1, y, currentAmount); // if we haven't reached the end of the current row, we move to the next column in the same row
    }

    private static void destroyTrue(boolean[][] mat, int x, int y) {
        if (x < 0 || y < 0 || x == mat.length || y == mat[0].length || !mat[x][y]) // if we have reached the end of the matrix or if we have reached a false value, we
            return;

        mat[x][y] = false;
        destroyTrue(mat, x + 1, y);
        destroyTrue(mat, x - 1, y);
        destroyTrue(mat, x, y + 1);
        destroyTrue(mat, x, y - 1);
    }

    private static String findPassword(Password p, int length, String current, char letterToAdd) {
        if (length == current.length() || (char) (letterToAdd - 1) == 'z') // if we have reached the desired length or we have tried all possible characters for the current position
            return current;

        String attempt = findPassword(p, length, current + letterToAdd, 'a');
        if (p.isPassword(attempt))
            return attempt;
        return findPassword(p, length, current, (char) (letterToAdd + 1));
    }

}