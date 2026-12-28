class Pair implements Comparable<Pair>{
    int val;
    int idx;
    Pair(int val, int idx){
        this.idx=idx;
        this.val=val;
    }
    public int compareTo(Pair that){
        return this.val-that.val;
    }
}
class Solution {

    public int[] arrayRankTransform(int[] arr) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i=0; i<arr.length; i++){
            pq.offer(new Pair(arr[i], i));
        }
        int rank = 0, pr = 0;
        while(!pq.isEmpty()){
            Pair p  = pq.poll();
            if(rank==0 || pr!=p.val ){
                rank++;
            }
            arr[p.idx]=rank;
            pr = p.val;
        }
        return arr;
        
    }
}