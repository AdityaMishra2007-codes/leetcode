class Solution {
    public int hIndex(int[] citations) {
        int n=citations.length;
        int ans=0;
        int[] arr=new int[n+1];
        for(int i=0;i<n;i++){
            if(citations[i]>=n){
                arr[n]+=1;
            }
            else{
                arr[citations[i]]+=1;
            }
            }
            for(int i=n;i>=0;i--){
            ans+=arr[i];
                 if(ans>=i){
                    return i;
            }
            }
            
          return 0;  
            
        }
    }
