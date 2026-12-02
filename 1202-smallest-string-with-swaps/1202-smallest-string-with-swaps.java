import java.util.*;

class Solution {
    class DSU{
        int[] rank;
        int[] parent;
        public DSU(int n){
            rank=new int[n];
            parent=new int[n];
            Arrays.fill(rank,0);
            for(int i=0;i<n;i++){
                parent[i]=i;
            }
        }

        public int find(int u){
            if(parent[u]==u) return u;
            return parent[u]=find(parent[u]);
        }

        public void union(int u,int v){
            int pu=find(u),pv=find(v);
            if (pu == pv) return;

            if (rank[pu]<rank[pv]){
                parent[pu]=parent[pv];
            } else if (rank[pu]>rank[pv]) {
                parent[pv]=parent[pu];
            }else{
                parent[pu]=parent[pv];
                rank[pv]++;
            }
        }

    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[] ptr=new int[n];
        DSU dsu=new DSU(n);

        for (List<Integer> pair : pairs) {
            int u = pair.get(0), v = pair.get(1);
            dsu.union(u, v);
        }

        HashMap<Integer,List<Character>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int par= dsu.find(i);
            if(!map.containsKey(par)) map.put(par,new ArrayList<>());
            map.get(par).add(s.charAt(i));
        }
        

        for(int key:map.keySet()){
            Collections.sort(map.get(key));
        }

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++){
            int par=dsu.find(i);
            List<Character> temp=map.get(par);
            sb.append(temp.get(ptr[par]));
            ptr[par]++;
        }
        return sb.toString();
    }
}