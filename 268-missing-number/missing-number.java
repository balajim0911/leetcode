class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
                    System.out.println(n);

        int sum=0;
        for(int i=0;i<=nums.length-1;i++){
            System.out.println(sum);
         System.out.println("...."+nums[i]);

            sum=sum+nums[i];

        }
        int total=(n*(n+1))/2;
        int miss=total-sum;
        System.out.println(sum);
         System.out.println(total);

        return miss;
    }
}