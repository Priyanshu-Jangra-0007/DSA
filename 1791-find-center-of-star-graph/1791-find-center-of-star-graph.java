// class Solution {
//     public int findCenter(int[][] edges) {
//         int v=edges.length+1;
//         int mat[][]=new int[v+1][v+1];
//         for(int i=0;i<edges.length;i++){
//             mat[edges[i][0]][edges[i][1]]=1;
//             mat[edges[i][1]][edges[i][0]]=1;
//         }
//         for(int i=0;i<mat.length;i++){
//             int count=0;
//             for(int j=0;j<mat.length;j++){
//                 if(mat[i][j]==1){
//                     count++;
//                 }
//             }
//             if(count==v-1){
//                 return i;
//             }
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int findCenter(int[][] edges) {
//         int e=edges.length;
//         int v=e+1;
//         ArrayList<ArrayList<Integer>> list=new ArrayList<>();
//         for(int i=0;i<=v;i++){
//             list.add(new ArrayList<>());
//         }
//         for(int i=0;i<e;i++){
//             list.get(edges[i][0]).add(edges[i][1]);
//             list.get(edges[i][1]).add(edges[i][0]);
//         }
//         for(int i=0;i<=v;i++){
//             if(list.get(i).size()==e){
//                 return i;
//             }
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int findCenter(int[][] edges) {
//         int e=edges.length;
//         int v=e+1;
//         ArrayList<ArrayList<Integer>> list=new ArrayList<>();
//         for(int i=0;i<=v;i++){
//             list.add(new ArrayList<>());
//         }
//         for(int i=0;i<e;i++){
//             list.get(edges[i][0]).add(edges[i][1]);
//             list.get(edges[i][1]).add(edges[i][0]);
//         }
//         for(int i=0;i<=v;i++){
//             if(list.get(i).size()==e){
//                 return i;
//             }
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int findCenter(int[][] edges) {
//         int e=edges.length;
//         int v=e+1;
//         int deg[]=new int[v+1];
//         for(int i=0;i<e;i++){
//             int u=edges[i][0];
//             int ve=edges[i][1];
//             deg[u]++;
//             deg[ve]++;
//         }
//         for(int i=0;i<deg.length;i++){
//             if(deg[i]==e){
//                 return i;
//             }
//         }
//         return -1;
//     }
// }

class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0];
        int b=edges[0][1];
        int c=edges[1][0];
        int d=edges[1][1];
        if(a==c || a==d){
            return a;
        }
        return b;
    }
}