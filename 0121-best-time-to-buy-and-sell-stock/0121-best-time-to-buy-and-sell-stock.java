class Solution {
    public int maxProfit(int[] arr) {
        int max_profit=0;
        int min_prise=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            max_profit=Math.max(max_profit,(arr[i]-min_prise));
            min_prise=Math.min(min_prise,arr[i]);
        }
        return max_profit;
    }
}