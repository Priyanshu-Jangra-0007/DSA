class Solution {
    public int countPrimes(int n) {
        if(n<=2) return 0;
        int arr[]=new int[n];
        Arrays.fill(arr,1);
        int cnt=0;
        arr[0]=0;
        arr[1]=0;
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