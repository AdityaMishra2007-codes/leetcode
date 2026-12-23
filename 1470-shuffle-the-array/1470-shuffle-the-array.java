class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans=new int[nums.length];
        int i=0;
        int j=1;
        int a=n;
        int w=0;
        while(w<n){
            ans[i]=nums[w];
            i+=2;
            w++;
        }
         while(a<2*n){
            ans[j]=nums[a];
            j+=2;
            a++;
        }
        return ans;
    }
}