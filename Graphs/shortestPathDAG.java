package Graphs;
import java.util.*;
class Pair{
    int node;
    int dist;
    Pair(int node,int dist){
        this.node = node;
        this.dist = dist;
    }
}
public class shortestPathDAG{
    public  static ArrayList<Integer> shortestPath(int N, int[][] edges) {
        List<List<Pair>> adj = new ArrayList<>();
        int vis[] = new int[N];
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> dist = new ArrayList<>();
        int src = 0;
        for(int i=0;i<N;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
        }
        for(int i=0;i<N;i++){
            if(vis[i]!=1)dfsTopo(i,vis,st,adj);
        }
        for(int i=0;i<N;i++)dist.add(-1);
        dist.set(src,0);
        while(!st.isEmpty()){
            int node = st.pop();
            int dis = dist.get(node);
            for(Pair it:adj.get(node)){
                int n = it.node;
                int wt = it.dist;
                if(dis == -1)continue;
                else if(dis+wt<dist.get(n) || dist.get(n)==-1)dist.set(n,dis+wt);
            }
    
        }
        return dist;
    
    }
    public static void dfsTopo(int node,int vis[],Stack<Integer> st,List<List<Pair>> adj){
        vis[node]=1;
        for(Pair it:adj.get(node)){
            if(vis[it.node]==0)dfsTopo(it.node,vis,st,adj);
        }
        st.add(node);
        return;
    }
    public static void main(String[] args) {
        int N = 6;
        int[][] edges = {{0,1,2},{0,4,1},{1,2,3},{4,2,2},{4,5,4},{5,3,1},{2,3,6}};
        ArrayList<Integer> ans = shortestPath(N,edges);
        System.out.println(ans);
    }
}