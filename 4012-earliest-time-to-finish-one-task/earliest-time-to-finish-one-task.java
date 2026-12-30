class Solution {
    public int earliestTime(int[][] tasks) {
        int min=Integer.MAX_VALUE;
        for(int a[]:tasks){
            int x=a[0]+a[1];
            min=Math.min(min,x);
        }
        return min;
    }
}