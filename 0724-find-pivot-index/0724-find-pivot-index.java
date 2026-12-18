class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] l = new int[n];
        l[0] = nums[0];
        int[] r = new int[n];
        r[n-1]=nums[n-1];
        for(int i=1; i<n; i++){
            l[i]=nums[i];
            l[i] += l[i-1];
        }
        for(int i=n-2; i>=0; i--){
            r[i] = nums[i];
            r[i] += r[i+1];
        }
        if(l[0]==r[0]) return 0;   
        for(int i=1; i<n-1; i++){
            if (l[i-1]==r[i+1]){
                return i;
            }
        }
        if(l[n-1]==r[n-1]) return n-1;
        return -1;

    }
}