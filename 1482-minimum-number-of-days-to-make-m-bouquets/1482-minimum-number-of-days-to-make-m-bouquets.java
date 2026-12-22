class Solution {
    public int minDays(int[] nums, int m, int k) {
        int l=Integer.MAX_VALUE;
        int r = Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            l = Math.min(l, nums[i]);
            r = Math.max(r, nums[i]);
        }
        int ans=-1;
        while(l<=r){
            int mid = l + (r-l)/2;
            int f=0, b=0;
            for(int a : nums){
                if(a<=mid){
                    f++;
                    if(f==k){
                        b++;
                        f=0;
                    }
                }
                else{
                    f=0;
                }
            }
            if(b>=m){
                ans=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return ans;
    }
}
