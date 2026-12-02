class RecentCounter {

    Deque<int[]> dq;
    public RecentCounter() {
        dq = new ArrayDeque<>();
    }
    
    public int ping(int t) {
        int[] time_line = {t-3000, t};
        while(!dq.isEmpty() && time_line[0] > dq.peekFirst()[1]) dq.poll();
        dq.offerLast(time_line);
        return dq.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);



        1, 100, 3001, 3002

            1             2
        [[-2999, 1], [-2900, 100], [1, 3000]]

 */