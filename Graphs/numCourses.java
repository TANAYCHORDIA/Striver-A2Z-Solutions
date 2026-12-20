package Graphs;

import java.util.ArrayList;

public class numCourses {
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        int vis[]=new int[numCourses];
        int pathVis[] = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            if(vis[i]==0){
                if(dfsCheck(i,vis,pathVis,adj))return false;
            }
        }
        return true;
    }
    public static boolean dfsCheck(int node,int[] vis,int pathVis[], ArrayList<ArrayList<Integer>> adj){
        vis[node]=1;
        pathVis[node]=1;
        for(int it:adj.get(node)){
            if(vis[it]==0){
                if(dfsCheck(it,vis,pathVis,adj))return true;
            }
            else if(pathVis[it]==1){
                    return true;
            }
        }
        pathVis[node]=0;
        return false;
    }
    public static void main(String[] args) {
        int numCourses = 2;
        int[][] prerequisites = {{1,0}};
        boolean result = canFinish(numCourses, prerequisites);
        System.out.println(result); // Output: true
    }
}
