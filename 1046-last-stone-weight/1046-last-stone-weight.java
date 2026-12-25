class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : stones){
            pq.offer(i);
        }
        while(pq.size()>1){
            int a = pq.poll();
            int b = pq.poll();
            int c = Math.abs(a-b);
            if(c!=0){
                pq.offer(c);
            }
            if(pq.isEmpty()) pq.offer(c);
        }
        return pq.poll();
    }
}