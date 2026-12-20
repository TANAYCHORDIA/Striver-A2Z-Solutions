package Graphs;

import java.util.LinkedList;
import java.util.Queue;

public class bipartite {
    public static boolean isBipartite(int[][] graph) {
        int v = graph.length;
        int color[] = new int[v];
        for(int i=0;i<v;i++)color[i]=-1;
        for(int i=0;i<v;i++){
            if(color[i]==-1){
                if(bfsCheck(i,color,graph)==false)return false;
            }
        }
        return true;
    }
    public static boolean bfsCheck(int start,int color[], int graph[][]){
        Queue<Integer> q = new LinkedList<>();
        color[start] = 0;
        q.add(start);
        while(!q.isEmpty()){
            int node  = q.poll();
            for(int it:graph[node]){
                if(color[it]==-1){
                    color[it] = 1-color[node];
                    q.add(it);
                }
                else if(color[it]==color[node])return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int graph[][] = {{1,3},{0,2},{1,3},{0,2}};
        System.out.println(isBipartite(graph));
    }
}
