package Graphs;
import java.util.*;
public class topoSort {
    public static int[] kahnAlgo(int v, ArrayList<ArrayList<Integer>> adj){
        int indegree[] = new int[v];
        int topo[] = new int[v];
        Queue<Integer> q  = new LinkedList<>();
        for(int i=0;i<v;i++){
            for(int it:adj.get(i)){
                indegree[it]++;
            }
        }
        for(int i=0;i<v;i++){
            if(indegree[i]==0)q.add(i);
        }
        int i=0;
        while(!q.isEmpty()){
            int node = q.poll();
            topo[i++]=node;
            for(int it:adj.get(node)){
                indegree[it]--;
                if(indegree[it]==0)q.add(it);
            }
        }
        return topo;
    }
    public static void main(String[] args) {
        int v = 6;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        // Add edges to the graph
        adj.get(5).add(2);
        adj.get(5).add(0);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);
        int topo[] = kahnAlgo(v, adj);
        System.out.println(Arrays.toString(topo));
    }
}
