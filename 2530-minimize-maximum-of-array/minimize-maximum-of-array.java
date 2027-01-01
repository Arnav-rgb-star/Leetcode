class Solution {

    boolean check(int m,int nums[]){
        int n = nums.length;
        long ch=0;
        boolean possible=true;

        int a[] = nums.clone();
        for(int i=n-1;i>=0;i--){
            if(i>0 && a[i]>m){
                ch+=(a[i]-m);
                a[i] = m;
            }
            else if(a[i]<m){
                long d =Math.min(ch,(m-a[i])); 
                ch-=d;
                a[i]+=d;
            }
        }
        for(int i=0;i<n;i++){
            if(a[i]>m){
                possible=false;
                break;
            }
        }

        return possible && ch==0;
    }
    public int minimizeArrayValue(int[] nums) {
        int n = nums.length;

        int r=0;
        for(int i=0;i<n;i++) r = Math.max(r,nums[i]);

        int l=0;
        int ans=r;
        while(l<=r){
            int m = l + (r-l)/2;

            if(check(m,nums)){
                ans = m;
                r =m-1;
            }else l=m+1;
        } 
        return ans;
    }
}