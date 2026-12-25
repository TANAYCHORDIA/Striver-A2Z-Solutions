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
public class shortestPathUndirectedgraphUnit {
    public static int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        Queue<Pair> q = new LinkedList<>();
        int dist[] = new int[adj.size()];
        for(int i=0;i<dist.length;i++)dist[i]=-1;
        dist[src] = 0;
        q.add(new Pair(src,dist[src]));
        while(!q.isEmpty()){
            int node = q.peek().node;
            int wt = q.poll().dist;
            for(int it:adj.get(node)){
                if(wt+1<dist[it]||dist[it]==-1){
                    dist[it] = wt+1;
                    q.add(new Pair(it,dist[it]));
                }
            }
        }
        return dist[dest];
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int N = 6;
        for(int i=0;i<N;i++)adj.add(new ArrayList<>());
        int[][] edges = {{0,1},{0,4},{1,2},{4,2},{4,5},{5,3},{2,3}};
        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        int src = 0;
        int dest = 3;
        System.out.println(shortestPath(adj,src,dest));
    }
}
