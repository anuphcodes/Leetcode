
class Solution {
    public int[] twoSum(int[] arr, int target) {

        int n = arr.length;

        // Outer loop picks one element at a time
        for (int i = 0; i < n; i++) {

            // Inner loop searches for another element
            for (int j = i + 1; j < n; j++) {

                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        // No such pair found
        return new int[]{-1, -1};
    }
}
