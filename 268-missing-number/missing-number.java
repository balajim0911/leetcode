class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;

        int sum=0;
        for(int i=0;i<=nums.length-1;i++){

            sum=sum+nums[i];

        }
        int total=(n*(n+1))/2;
        int miss=total-sum;

        return miss;
    }
}