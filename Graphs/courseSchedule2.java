package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class courseSchedule2{
    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<Integer> topo = new ArrayList<>();
        int inDegree[] = new int[numCourses];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        for(int i=0;i<numCourses;i++){
            for(int it: adj.get(i))inDegree[it]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++)if(inDegree[i]==0)q.add(i);
        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);
            for(int it: adj.get(node)){
                inDegree[it]--;
                if(inDegree[it]==0)q.add(it);
            }
        }
        if(topo.size()==numCourses){
            int[] ans = new int[topo.size()];
            for (int i = 0; i < topo.size(); i++) {
                ans[i] = topo.get(i);
            }
            return ans;
        }
        return (new int[0]);
    }
    public static void main(String[] args) {
        int numCourses = 4;
        int[][] prerequisites = {{1,0},{2,0},{3,1},{3,2}};
        int[] order = findOrder(numCourses, prerequisites);
        if (order.length == 0) {
            System.out.println("No valid course order exists.");
        } else {
            System.out.print("Course order: ");
            for (int course : order) {
                System.out.print(course + " ");
            }
            System.out.println();
        }
    }
}