class Info implements Comparable<Info> {
    int start;
    int end;
    public Info(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public int compareTo(Info o) {
        return Integer.compare(this.start, o.start);
    }
}

class Solution {
    public int[][] merge(int[][] intervals) {
        PriorityQueue<Info> pq = new PriorityQueue<>();
        for(int[] in: intervals){
            pq.offer(new Info(in[0], in[1]));
        }

        List<int[]> answer = new ArrayList<>();

        Info ii = pq.poll();
        int s = ii.start;
        int e = ii.end;

        while(!pq.isEmpty()) {
            ii = pq.poll();
            if(ii.start<=e) {
                e = Math.max(e, ii.end);
            } else {
                answer.add(new int[]{s,e});

                s = ii.start;
                e = ii.end;
            }
        }
        //마지막 추가
        answer.add(new int[]{s,e});
        return answer.toArray(new int[0][]);
    }
}