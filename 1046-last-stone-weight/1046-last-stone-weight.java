class Solution {
    public int lastStoneWeight(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : arr){
            pq.offer(i);
        }
        while(pq.size()>1){
            int f = pq.poll();
            int s = pq.poll();
            if(f!=s){
                pq.offer(Math.abs(f-s));
            }
        }
        if(pq.isEmpty()) return 0;
        return pq.peek();


    }
}