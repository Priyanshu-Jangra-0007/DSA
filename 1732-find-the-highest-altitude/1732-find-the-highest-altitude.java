class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int prefix[]=new int [n];
        prefix[0]=gain[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+gain[i];
        }
        int maxi=-(int) 1e9;
        for(int x:prefix){
            maxi=Math.max(x,maxi);
        }
        return maxi<=0 ? 0 : maxi;
    }
}