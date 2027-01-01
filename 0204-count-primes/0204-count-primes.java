class Solution {
    public int countPrimes(int n) {
        int arr[]=new int[n];
        if(n<=2) return 0;
        int cnt=0;
        for(int i=2;i<n;i++){
            arr[i]=1;
        }
        for(int i=2;i<n;i++){
            if(arr[i]==1){
                for(int j=i*2;j<n;j+=i){
                    arr[j]=0;
                }
                cnt++;
            }
        }
        return cnt;
    }
}