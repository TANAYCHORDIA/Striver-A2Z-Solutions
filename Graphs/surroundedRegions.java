package Graphs;
import java.util.LinkedList;
import java.util.Queue;
class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}
public class surroundedRegions{
    public static void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        Queue<Pair> q = new LinkedList<>();
        int vis[][] = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O' && (i==0 || i==m-1 || j==0 || j==n-1)){
                    q.add(new Pair(i,j));
                    vis[i][j]=1;
                }
                else if(board[i][j]=='X')vis[i][j]=1;
            }
        }
        while(!q.isEmpty()){
            int r = q.peek().row;
            int c = q.poll().col;
            if(r-1>0 && board[r-1][c]=='O' && vis[r-1][c]==0){
                vis[r-1][c]=1;
                q.add(new Pair(r-1,c));
            }
            if(r+1<m-1 && board[r+1][c]=='O' && vis[r+1][c]==0){
                vis[r+1][c]=1;
                q.add(new Pair(r+1,c));
            }
            if(c+1<n-1 && board[r][c+1]=='O' && vis[r][c+1]==0){
                vis[r][c+1]=1;
                q.add(new Pair(r,c+1));
            }
            if(c-1>0 && board[r][c-1]=='O' && vis[r][c-1]==0){
                vis[r][c-1]=1;
                q.add(new Pair(r,c-1));
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==0)board[i][j]='X';
            }
        }

    }
    public static void main(String[] args) {
        char[][] board = {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}
        };
        solve(board);
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
}