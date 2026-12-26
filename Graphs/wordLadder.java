package Graphs;
import java.util.*;
class Pair{
    String word;
    int dist = 0;
    Pair(String word,int dist){
        this.word = word;
        this.dist = dist;
    }
}
public class wordLadder{
    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair> q = new LinkedList<>();
        Set<String> st = new HashSet<>();
        int n = wordList.size();
        for(int i=0;i<n;i++)st.add(wordList.get(i));
        q.add(new Pair(beginWord,1));
        st.remove(beginWord);
        while(!q.isEmpty()){
            String word = q.peek().word;
            int wt = q.poll().dist;
            if(word.equals(endWord))return wt;
            for(int i=0;i<word.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char replaceArray[] = word.toCharArray();
                    replaceArray[i] = ch;
                    String replacedWord = new String(replaceArray);
                    if(st.contains(replacedWord)){
                        st.remove(replacedWord);
                        q.add(new Pair(replacedWord,wt+1));
                    }
                }
            }
        }
        return 0;
    }
    public static void main(String args[]){
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new ArrayList<>();
        wordList.add("hot");
        wordList.add("dot");
        wordList.add("dog");
        wordList.add("lot");
        wordList.add("log");
        wordList.add("cog");
        System.out.println(ladderLength(beginWord,endWord,wordList));
    }
}

/*
This is a brute force solution to the word ladder problem. The idea is to create a graph where each word is a node and there is an edge between two nodes if they differ by exactly one character. Then we can use BFS to find the shortest path from the beginWord to the endWord.
class Pair{
    int node;
    int dist = 0;
    Pair(int node,int dist){
        this.node = node;
        this.dist = dist;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord))return 0;
        int n = wordList.size();
        Queue<Pair> q = new LinkedList<>();
        int dist[] = new int[n+1];
        int src = 0;
        int dst = wordList.indexOf(endWord)+1;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n+1;i++){
            dist[i]=-1;
        }
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            int cnt = 0;
            for(int j=0;j<wordList.get(i).length();j++)if(beginWord.charAt(j)!=wordList.get(i).charAt(j))cnt++;
            if(cnt==1){
                adj.get(0).add(i+1);
                adj.get(i+1).add(0);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int cnt = 0;
                for(int k =0;k<wordList.get(j).length();k++){
                    if(wordList.get(i).charAt(k)!=wordList.get(j).charAt(k))cnt++;
                }
                if(cnt == 1){
                    adj.get(i+1).add(j+1);
                    adj.get(j+1).add(i+1);
                }
            }
        }
        dist[src]=0;
        q.add(new Pair(0,dist[src]));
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
        if(dist[dst]==-1)return 0;
        return dist[dst]+1;
    }
}
*/