
class Solution {
    public int minimumBuckets(String hamsters) {

        // Convert String into character array for easy modification
        char[] arr = hamsters.toCharArray();

        int n = arr.length;
        int cnt = 0;

        // Traverse every cell
        for (int i = 0; i < n; i++) {

            // Check if the current cell contains a hamster
            if (arr[i] == 'H') {

                // If the left cell already has a bucket,
                // this hamster is already served
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing a bucket on the right
                // because it may also serve the next hamster
                if (i < n - 1 && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    cnt++;
                }

                // If right side is unavailable,
                // try placing a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    cnt++;
                }

                // If neither side is empty,
                // this hamster cannot be fed
                else {
                    return -1;
                }
            }
        }

        // Return the minimum number of buckets placed
        return cnt;
    }
}
