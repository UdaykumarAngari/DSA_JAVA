class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;

        int left = 0;
        int right  =  n - 1;

        int leftSum = 0;
        int rightSum = 0;


        int size = n - k;

        for(int i = 0 ; i < k ; i++){
            leftSum += cardPoints[i];
            left++;
        }
        
        left--;
        int max = leftSum;

        while(right >= size && left >= 0){

            rightSum += cardPoints[right];
            leftSum -= cardPoints[left];

            max = Math.max(max, leftSum + rightSum);


            right--;
            left--;
        }

        return max;
    }
}