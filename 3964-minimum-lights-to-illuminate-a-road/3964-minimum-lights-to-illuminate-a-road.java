class Solution {
    public int minLights(int[] l) {
        int n=l.length;
        int[] check=new int[n+1];
        for(int i=0;i<n;i++){
            if(l[i]>0){
                int v=l[i];
                int left=Math.max(0,i-v);
                int right=Math.min(n-1,i+v);
                check[left]++;
                check[right+1]--;
            }
        }
        int curr=0;
        int[] cov=new int[n];
        for(int i=0;i<n;i++){
            curr+=check[i];
            cov[i]=curr;
        }
        int ans=0;
        int i=0;
        while(i<n){
            if(cov[i]<=0){
                ans++;
                i+=3;
            }else{
                i++;
            }
        }
        return ans;
    }
}