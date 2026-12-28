class Solution {
    public boolean isNStraightHand(int[] hand, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : hand)
            map.put(i, map.getOrDefault(i, 0) + 1);

        for (int i : map.keySet())
            pq.offer(i);
        while (!map.isEmpty()) {
            int key = pq.peek();
            for (int i = key; i < key + k; i++) {
                if (!map.containsKey(i))
                    return false;
                map.put(i, map.get(i) - 1);
                if (map.get(i) == 0) {
                    if (pq.peek() != i)
                        return false;
                    pq.poll();
                    map.remove(i);
                }

            }
        }
        return true;
    }
}