import java.util.*;

class Solution {
    public void dfs(int curr,List<Integer> path,HashMap<Integer,List<Integer>> graph){
        while(!graph.get(curr).isEmpty()){
            int next=graph.get(curr).removeLast();
            dfs(next,path,graph);
        }
        path.add(curr);
    }
    public int[][] validArrangement(int[][] pairs) {
        int n=pairs.length;
        HashMap<Integer,List<Integer>> graph=new HashMap<>();
        HashMap<Integer,Integer> indeg=new HashMap<>();
        HashMap<Integer,Integer> outdeg=new HashMap<>();
        for(int []pair:pairs){
            int u=pair[0],v=pair[1];
            graph.putIfAbsent(u,new ArrayList<>());
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(u).add(v);
            indeg.put(v,indeg.getOrDefault(v,0)+1);
            outdeg.put(u,outdeg.getOrDefault(u,0)+1);
        }



        int start = pairs[0][0];

        for(int v:graph.keySet()){
            if(outdeg.getOrDefault(v,0)-indeg.getOrDefault(v,0)==1){
                start=v;
                break;
            }
        }
        List<Integer> path=new ArrayList<>();
        dfs(start,path,graph);
        Collections.reverse(path);

        int[][] ans=new int[n][2];
        int idx=0;
        for(int i=1;i<path.size();i++){
            ans[i-1][0]=path.get(i-1);
            ans[i-1][1]=path.get(i);
        }
        return ans;

    }
}