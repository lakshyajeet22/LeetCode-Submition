class Pair implements Comparable<Pair>{
    int key;
    int val;
    Pair(int key, int val){
        this.key=key;
        this.val=val;
    }
    public int compareTo(Pair that){
        return this.val-that.val;
    }
}
class Solution {
    public int[][] kClosest(int[][] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<arr.length; i++){
            map.put(i, arr[i][0]*arr[i][0] + arr[i][1]* arr[i][1]);

        }
        for(int i : map.keySet()){
            pq.offer(new Pair(i, map.get(i)));
            if(pq.size()>k) pq.poll();
        }
        int[][] ans = new int[pq.size()][2];
        int i=0;
        while(!pq.isEmpty()){
            ans[i++]=arr[pq.poll().key];
        }
        return ans;
    }
}