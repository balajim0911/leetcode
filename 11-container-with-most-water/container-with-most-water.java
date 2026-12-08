class Solution {
    public int maxArea(int[] height) {
        int h=height.length;
        int l=0;
        int r=h-1;
        int hgt;
        int wdt;
        int area;
        int max=0;
        while(l<r){
            hgt=Math.min(height[l],height[r]);
            wdt=r-l;
            area=hgt*wdt;
            if(area>max){
                max=area;
            }
            if(height[l]<height[r]){
                l++;
            }
            else{
                r--;
            }
       }
       return max;
    }
}