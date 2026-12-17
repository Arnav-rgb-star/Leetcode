class Solution {

int dp[];

    int f(int i,int a[]){
        
        if(i == a.length) return 0;
        if(i==a.length-1) return 1;

        if(dp[i]!=0) return dp[i];
        
        if(a[i]<=a[i+1]) return dp[i] = 1+f(i+1,a);

        return dp[i] = 1;

    }

    public int longestSubarray(int[] nums) {
        int max=1;
        int l=0;
        dp = new int[nums.length];

        for(int i=0;i<nums.length;i++){

            int r = f(i+1,nums);

            int ans = 1+Math.max(r,l);

            if(i>0 && i<(nums.length-1) && nums[i-1]<=nums[i+1]){
                ans = l+r+1;
            }

            if(i>0 && nums[i-1]<=nums[i]) ++l;
            else l=1;

            max = Math.max(max,ans);
        }
        return max;
    }
}