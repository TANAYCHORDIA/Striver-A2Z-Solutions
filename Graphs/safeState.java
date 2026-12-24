package Graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class safeState {
    public static List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> adjRev = new ArrayList<>();
        int v = graph.length;
        int inDegree[] = new int[v];
        for(int i=0;i<v;i++){
            adjRev.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++){
            for(int it:graph[i]){
                adjRev.get(it).add(i);
                inDegree[i]++;
            }
        }
        List<Integer> topo = new ArrayList<>();
        Queue<Integer> q  = new LinkedList<>();
        for(int i=0;i<v;i++){
            if(inDegree[i]==0)q.add(i);
        }
        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);
            for(int it:adjRev.get(node)){
                inDegree[it]--;
                if(inDegree[it]==0)q.add(it);
            }
        }
        Collections.sort(topo);
        return topo;
    }
    public static void main(String[] args) {
        int[][] graph = {{1,2},{2,3},{5},{0},{5},{},{}};
        List<Integer> safeNodes = eventualSafeNodes(graph);
        System.out.println(safeNodes);
    }
}
