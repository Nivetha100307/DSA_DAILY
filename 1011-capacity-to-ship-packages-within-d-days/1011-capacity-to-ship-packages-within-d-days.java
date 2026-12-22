class Solution {
    public int shipWithinDays(int[] arr, int d) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
            sum += arr[i];
        }
        int l = max;
        int r = sum;
        int ans = sum;
        while(l <= r) {
            int mid = l + (r - l) / 2;
            int days = 1;
            int load = 0;
            for(int i = 0; i < arr.length; i++) {
                if(load + arr[i] > mid) {
                    days++;
                    load = 0;
                }
                load += arr[i];
            }
            if(days <= d) {
                ans = mid;
                r = mid - 1;
            }
            else {
                l = mid + 1;
            }
        }
        return ans;
    }
}
