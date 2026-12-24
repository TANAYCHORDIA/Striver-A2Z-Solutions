package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class alien {
    public static String foreignDictionary(String[] words) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int present[] = new int[26];
        int inDegree[] = new int[26];
        int k = 0;
        for(int i=0;i<26;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words[i].length();j++){
                int ch = words[i].charAt(j)-'a';
                if(present[ch]==0){
                    present[ch]=1;
                    k++;
                }
            }
        }
        for(int i=0;i<words.length-1;i++){
            int cnt = 0;
            while(cnt<words[i].length() && cnt<words[i+1].length()){
                if(words[i].charAt(cnt)!=words[i+1].charAt(cnt)){
                    adj.get(words[i].charAt(cnt)-'a').add(words[i+1].charAt(cnt)-'a');
                    inDegree[words[i+1].charAt(cnt)-'a']++;
                    break;
                }
                cnt++;
            }
            if(cnt>=words[i+1].length() && cnt<words[i].length())return "";      
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<26;i++){
            if(present[i]==1 && inDegree[i]==0)q.add(i);
        }
        List<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);
            for(int it:adj.get(node)){
                inDegree[it]--;
                if(inDegree[it]==0)q.add(it);
            }
        }
        if(topo.size()!=k)return "";
        String ans = "";
        for(int i=0;i<topo.size();i++){
            ans+=(char)('a'+topo.get(i));
        }
        return ans;
    }
    public static void main(String[] args) {
        String[] words = {"wrt", "wrf", "er", "ett", "rftt"};
        String order = foreignDictionary(words);
        if (order.isEmpty()) {
            System.out.println("No valid character order exists.");
        } else {
            System.out.println("Character order: " + order);
        }
    }
}
