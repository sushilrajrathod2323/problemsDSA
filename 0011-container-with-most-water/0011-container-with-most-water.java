class Solution {
    public int maxArea(int[] arr) {
        int ans=0;
        int n=arr.length;
        int low=0,hi=n-1;
        while(low<=hi)
        {
            ans=Math.max(ans,((hi-low)*(Math.min(arr[low],arr[hi]))));
            if(arr[low]<=arr[hi])
                low++;
            else
                hi--;
        }
        return ans;
    }
}