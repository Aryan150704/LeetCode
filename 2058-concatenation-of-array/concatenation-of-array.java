class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int ans[]=new int[2*n];
        for(int i=0;i<n;i++){
            int nu=nums[i];
            ans[i]=nu;
            ans[i+n]=nu;
        }
        return ans;
    }
}