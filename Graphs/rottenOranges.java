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
public class rottenOranges {
    public static int orangesRotting(int[][] grid) {
        int cnt=0;
        int ans = 0;
        Queue<Pair> q = new LinkedList<>();
        int r = grid.length;
        int c = grid[0].length;
        int vis[][] = new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]==2){
                    vis[i][j]=1;
                    q.add(new Pair(i,j));
                }
                if(grid[i][j]==1)cnt++;
            }
        }
        while(!q.isEmpty()){
            Queue<Pair> temp = new LinkedList<>();
            int len = q.size();
            for(int i=0;i<len;i++){
                int m = q.peek().row;
                int n = q.remove().col;
                if(m>0 && grid[m-1][n]==1 && vis[m-1][n]==0){
                    temp.add(new Pair(m-1,n));
                    vis[m-1][n]=1;
                    cnt--;
                }
                if(m<r-1 && grid[m+1][n]==1 && vis[m+1][n]==0){
                    temp.add(new Pair(m+1,n));
                    vis[m+1][n]=1;
                    cnt--;
                }
                if(n>0 && grid[m][n-1]==1 && vis[m][n-1]==0){
                    temp.add(new Pair(m,n-1));
                    vis[m][n-1]=1;
                    cnt--;
                }
                if(n<c-1 && grid[m][n+1]==1 && vis[m][n+1]==0){
                    temp.add(new Pair(m,n+1));
                    vis[m][n+1]=1;
                    cnt--;
                }
            }
            if(temp.isEmpty()){
                break;
            }
            q.addAll(temp);
            ans++;
        }
        if(cnt>0)return -1;
        return ans;
    }
    public static void main(String[] args) {
        int[][] grid = {{2,1,1},
                        {1,1,0},
                        {0,1,1}};
        System.out.println(orangesRotting(grid));
    }
}
