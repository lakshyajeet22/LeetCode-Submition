class Pair implements Comparable<Pair> {
    int key;
    int val;

    Pair(int key, int val) {
        this.key = key;
        this.val = val;
    }

    public int compareTo(Pair obj) {
        return this.val - obj.val;
    }

}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        for (int i : map.keySet()) {
            pq.offer(new Pair(i, map.get(i)));
            if (pq.size() > k)
                pq.poll();
        }
        int[] ans = new int[k];
        int i=0;
        while (!pq.isEmpty()) {
            ans[i++] = pq.poll().key;
        }
        return ans;
    }
}