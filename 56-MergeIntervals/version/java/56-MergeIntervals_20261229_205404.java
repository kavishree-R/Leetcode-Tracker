// Last updated: 12/29/2026, 8:54:04 PM
1class Solution {
2    public int[][] merge(int[][] intervals) {
3
4        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
5        List<int[]> rez = new ArrayList<>();
6        rez.add(intervals[0]);
7
8        for (int i = 1; i < intervals.length; i++) {
9
10            int[] last = rez.get(rez.size() - 1);
11            int[] current = intervals[i];
12
13            if (last[1] >= current[0]) {
14                last[1] = Math.max(last[1], current[1]);
15            } else {
16                rez.add(current);
17            }
18        }
19
20        return rez.toArray(new int[rez.size()][]);
21    }
22}