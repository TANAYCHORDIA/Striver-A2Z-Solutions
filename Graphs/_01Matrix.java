package Graphs;
import java.util.*;
class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}
public class _01Matrix{
    public static int[][] updateMatrix(int[][] mat) {
        int r = mat.length;
        int c = mat[0].length;
        int vis[][] = new int[r][c];
        int ans[][] = new int[r][c];
        Queue<Pair> q0 = new LinkedList<>();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(mat[i][j]==0){
                    q0.add(new Pair(i,j));
                    vis[i][j]=1;
                }
            }
        }
        if(q0.size()==0)return ans;
        int cnt=0;
        while(!q0.isEmpty()){
            int length = q0.size();
            cnt++;
            for(int i=0;i<length;i++){
                int m = q0.peek().row;
                int n = q0.remove().col;
                if(m-1>=0  && mat[m-1][n]==1 && vis[m-1][n]==0){
                    vis[m-1][n]=1;
                    q0.add(new Pair(m-1,n));
                    ans[m-1][n]=cnt;
                }
                if(m+1<r  && mat[m+1][n]==1 && vis[m+1][n]==0){
                    vis[m+1][n]=1;
                    q0.add(new Pair(m+1,n));
                    ans[m+1][n]=cnt;
                }
                if(n-1>=0  && mat[m][n-1]==1 && vis[m][n-1]==0){
                    vis[m][n-1]=1;
                    q0.add(new Pair(m,n-1));
                    ans[m][n-1]=cnt;
                }
                if(n+1<c  && mat[m][n+1]==1 && vis[m][n+1]==0){
                    vis[m][n+1]=1;
                    q0.add(new Pair(m,n+1));
                    ans[m][n+1]=cnt;
                }

            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int mat[][] = {{0,0,0},{0,1,0},{1,1,1}};
        int ans[][] = updateMatrix(mat);
        for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans[0].length;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
    }
}