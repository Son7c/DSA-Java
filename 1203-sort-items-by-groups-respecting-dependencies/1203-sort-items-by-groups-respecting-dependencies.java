import java.util.*;

class Solution {
    public List<Integer> topSort(int n,List<List<Integer>> graph,int[] indeg){

        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indeg[i]==0) q.add(i);
        }

        List<Integer> order=new ArrayList<>();
        while(!q.isEmpty()){
            int curr=q.poll();
            order.add(curr);
            for(int next:graph.get(curr)){
                indeg[next]--;
                if(indeg[next]==0) q.add(next);
            }
        }
        return order;
    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        int[] indeg=new int[n];

        for(int i=0;i<n;i++){
            for(int next:beforeItems.get(i)){
                graph.get(next).add(i);
                indeg[i]++;
            }
        }

        List<Integer> itemOrder=topSort(n,graph,indeg);

        graph=new ArrayList<>();

        for(int i=0;i<n;i++){
            if(group[i]==-1){
                group[i]=m++;
            }
        }
        indeg=new int[m];
        for(int i=0;i<m;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int prev:beforeItems.get(i)){
                if(group[i]==group[prev]) continue;
                graph.get(group[prev]).add(group[i]);
                indeg[group[i]]++;
            }
        }

        List<Integer> groupOrder=topSort(m,graph,indeg);

        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        List<List<Integer>> groupedItems=new ArrayList<>();
        for(int i=0;i<m;i++){
            groupedItems.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            int gp=group[itemOrder.get(i)];
            groupedItems.get(gp).add(itemOrder.get(i));
        }

        int[] ans=new int[n];
        int idx=0;
        for(int i=0;i<m;i++){
            int gpNo=groupOrder.get(i);
            for(int next:groupedItems.get(gpNo)){
                ans[idx++]=next;
            }
        }

        return ans;

    }
}