class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String, Integer> map = new LinkedHashMap<>();

        // Step 1: Count frequency of every string
        for(String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Step 2: Traverse in insertion order
        for(String str : map.keySet()) {

            if(map.get(str) == 1) {
                k--;

                if(k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}