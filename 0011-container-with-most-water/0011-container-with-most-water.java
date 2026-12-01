class Solution {
    public int maxArea(int[] h) {
        int max = 0;
        int l = 0;
        int r = h.length - 1;
        int a = 0;
        while(l < r){
            a = (r - l) * Math.min(h[l], h[r]);
            max = Math.max(max, a);
            if(h[l] < h[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return max;
    }
}