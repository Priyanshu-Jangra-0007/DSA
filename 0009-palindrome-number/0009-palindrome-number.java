class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        return x==rev(x);
    }
    public static int rev(int n){
        int rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        return rev;
    }
}