package Graphs;
import java.util.LinkedList;
import java.util.Queue;
class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}
public class noOfEnclaves {
    public static int numEnclaves(int[][] grid) {
            Queue<Pair> q = new LinkedList<>();
            int r = grid.length;
            int c = grid[0].length;
            int vis[][] = new int[r][c];
            for(int i=0;i<c;i++){
                if(grid[0][i]==1){
                    vis[0][i]=1;
                    q.add(new Pair(0,i));
                }
            }   
            for(int i=0;i<c;i++){
                if(grid[r-1][i]==1){
                    vis[r-1][i]=1;
                    q.add(new Pair(r-1,i));
                }
            }
            for(int i=0;i<r;i++){
                if(grid[i][0]==1){
                    vis[i][0]=1;
                    q.add(new Pair(i,0));
                }
            }
            for(int i=0;i<r;i++){
                if(grid[i][c-1]==1){
                    vis[i][c-1]=1;
                    q.add(new Pair(i,c-1));
                }
            }
            while(!q.isEmpty()){
                int m = q.peek().row;
                int n = q.remove().col;
                if(m>0 && grid[m-1][n]==1 && vis[m-1][n]==0){
                    q.add(new Pair(m-1,n));
                    vis[m-1][n]=1;
                }
                if(m<r-1 && grid[m+1][n]==1 && vis[m+1][n]==0){
                    q.add(new Pair(m+1,n));
                    vis[m+1][n]=1;
                }
                if(n>0 && grid[m][n-1]==1 && vis[m][n-1]==0){
                    q.add(new Pair(m,n-1));
                    vis[m][n-1]=1;
                }
                if(n<c-1 && grid[m][n+1]==1 && vis[m][n+1]==0){
                    q.add(new Pair(m,n+1));
                    vis[m][n+1]=1;
                }
            }
            int x=0,y=0;
            for(int i=0;i<r;i++){
                for(int j=0;j<c;j++){
                    if(grid[i][j]==1)x++;
                    if(vis[i][j]==1)y++;
                }
            }
            return(x-y);
    } 
    public static void main(String[] args) {
        int[][] grid = {{0,0,0,1,1,1,0,0},
                        {0,1,1,1,0,1,0,0},
                        {0,1,0,1,0,1,1,0},
                        {0,1,0,1,1,1,0,0},
                        {0,0,0,0,0,0,0,0}};
        System.out.println(numEnclaves(grid));
    }
}