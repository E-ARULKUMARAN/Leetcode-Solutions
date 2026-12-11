class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals,(a,b) -> a[0]!=b[0] ?Integer.compare(a[0],b[0]):Integer.compare(a[1],b[1]));
        int t=intervals[0][1],count=0;
        System.out.println(Arrays.deepToString(intervals));
        for(int i=1;i<n;i++){
            if(t>intervals[i][0]){
                count++;
                t=Math.min(t,intervals[i][1]);
            }
            else{
                t=intervals[i][1];
            }
        }
        return count;
    }
}