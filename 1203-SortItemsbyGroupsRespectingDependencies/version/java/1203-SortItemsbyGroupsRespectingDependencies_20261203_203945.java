// Last updated: 12/3/2026, 8:39:45 PM
1class Solution {
2    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree) {
3        int count = graph.size();
4        Queue<Integer> queue = new ArrayDeque<>();
5        List<Integer> order = new ArrayList<>(count);
6
7        for (int i = 0; i < count; i++) {
8            if (inDegree[i] == 0) {
9                queue.offer(i);
10            }
11        }
12
13        while (!queue.isEmpty()) {
14            int curr = queue.poll();
15            order.add(curr);
16            for (int neighbor : graph.get(curr)) {
17                if (--inDegree[neighbor] == 0) {
18                    queue.offer(neighbor);
19                }
20            }
21        }
22
23        return order.size() == count ? order : Collections.emptyList();
24    }
25
26    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
27        int groupCount = m;
28        for (int i = 0; i < n; i++) {
29            if (group[i] == -1) {
30                group[i] = groupCount++;
31            }
32        }
33
34        List<List<Integer>> itemGraph = new ArrayList<>(n);
35        List<List<Integer>> groupGraph = new ArrayList<>(groupCount);
36        int[] itemInDegree = new int[n];
37        int[] groupInDegree = new int[groupCount];
38
39        for (int i = 0; i < n; i++) {
40            itemGraph.add(new ArrayList<>());
41        }
42        for (int g = 0; g < groupCount; g++) {
43            groupGraph.add(new ArrayList<>());
44        }
45
46        for (int i = 0; i < n; i++) {
47            int toGroup = group[i];
48            for (int prev : beforeItems.get(i)) {
49                itemGraph.get(prev).add(i);
50                itemInDegree[i]++;
51
52                int fromGroup = group[prev];
53                if (fromGroup != toGroup) {
54                    groupGraph.get(fromGroup).add(toGroup);
55                    groupInDegree[toGroup]++;
56                }
57            }
58        }
59
60        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree);
61        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree);
62
63        if (groupOrder.isEmpty() || itemOrder.isEmpty()) {
64            return new int[0];
65        }
66
67        List<List<Integer>> groupedItems = new ArrayList<>(groupCount);
68        for (int g = 0; g < groupCount; g++) {
69            groupedItems.add(new ArrayList<>());
70        }
71        for (int item : itemOrder) {
72            groupedItems.get(group[item]).add(item);
73        }
74
75        int[] ans = new int[n];
76        int pos = 0;
77        for (int g : groupOrder) {
78            for (int item : groupedItems.get(g)) {
79                ans[pos++] = item;
80            }
81        }
82
83        return ans;
84    }
85}