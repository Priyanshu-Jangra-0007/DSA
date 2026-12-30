class Solution {
    public int countPrimes(int n) {
        int cnt=0;
        int prime[]=new int[n+1];
        Arrays.fill(prime,1);
        prime[0]=0;
        if(n>=1) prime[1]=0;
        for(int i=2;i<=n/i;i++){
            if(prime[i]==1){
                for(int j=i*i;j<n;j+=i){
                    prime[j]=0;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(prime[i]==1) cnt++;
        }
        return cnt;
    }
}