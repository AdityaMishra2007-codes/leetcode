class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map1=new HashMap<>();
        int i=0;
        while(i<edges.length){
            map1.put(edges[i][0],map1.getOrDefault(edges[i][0],0)+1);
            map1.put(edges[i][1],map1.getOrDefault(edges[i][1],0)+1);
            i++;
        }
        int m=-1;
        int c=-1;
        for(Map.Entry<Integer,Integer> entry : map1.entrySet()){
            if (entry.getValue() > m) {
                m = entry.getValue();
                c=entry.getKey();
        }
        }
        return c;
        

    }
}