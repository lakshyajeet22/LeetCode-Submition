class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char ch : tasks) {
            freq[ch - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i : freq) {
            if (i > 0)
                pq.offer(i);
        }
        int time = 0;
        Queue<Pair> q = new LinkedList<>();
        while (!pq.isEmpty() || !q.isEmpty()) {
            time++;

            if (!pq.isEmpty()) {
                int a = pq.poll();
                if (a - 1 > 0)
                    q.offer(new Pair(a - 1, time + n));
            }

            if (q.peek() != null && q.peek().t <= time)
                pq.offer(q.poll().key);
        }
        return time;
    }
}

class Pair {
    int key;
    int t;

    Pair(int key, int t) {
        this.key = key;
        this.t = t;
    }
}