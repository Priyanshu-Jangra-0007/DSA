class Solution {
    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        boolean arr1[]=new boolean[n];
        boolean arr2[]=new boolean[m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    arr1[i]=true;
                    arr2[j]=true;
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr1[i]==true){
                    matrix[i][j]=0;
                }
                else if(arr2[j]==true){
                    matrix[i][j]=0;
                }
            }
        }
    }
}