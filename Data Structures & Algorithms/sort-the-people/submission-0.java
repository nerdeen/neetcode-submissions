class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        PriorityQueue<Map.Entry<String,Integer>> pq=new PriorityQueue<>(
            (a,b)->Integer.compare(b.getValue(), a.getValue())
            );
           for(int i=0;i<names.length;i++){
            pq.offer(new AbstractMap.SimpleEntry<>(names[i], heights[i]));
           } 
           String[] result=new String[names.length];
           int i=0;
          while(!pq.isEmpty()){
            Map.Entry<String,Integer> temp=pq.poll();
            result[i++]=temp.getKey();
          } 
          return result;
    }
}