// Last updated: 12/2/2026, 6:29:26 PM
1import java.util.*;
2
3class Solution {
4    int[] parent;
5
6    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
7        int n = s.length();
8        parent = new int[n];
9
10        for (int i = 0; i < n; i++) {
11            parent[i] = i;
12        }
13
14        for (List<Integer> p : pairs) {
15            union(p.get(0), p.get(1));
16        }
17
18        Map<Integer, List<Integer>> groups = new HashMap<>();
19
20        for (int i = 0; i < n; i++) {
21            int root = find(i);
22            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
23        }
24
25        char[] ans = s.toCharArray();
26
27        for (List<Integer> idxs : groups.values()) {
28            List<Character> chars = new ArrayList<>();
29
30            for (int idx : idxs) {
31                chars.add(s.charAt(idx));
32            }
33
34            Collections.sort(idxs);
35            Collections.sort(chars);
36
37            for (int i = 0; i < idxs.size(); i++) {
38                ans[idxs.get(i)] = chars.get(i);
39            }
40        }
41
42        return new String(ans);
43    }
44
45    private int find(int x) {
46        if (parent[x] != x) {
47            parent[x] = find(parent[x]);
48        }
49        return parent[x];
50    }
51
52    private void union(int a, int b) {
53        parent[find(a)] = find(b);
54    }
55}