class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        char[] str = s.toCharArray();

        ArrayList<Integer>[] arr = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            arr[i] = new ArrayList<>();
        }

        for (List<Integer> li : pairs) {
            int u = li.get(0);
            int v = li.get(1);

            arr[u].add(v);
            arr[v].add(u);
        }
        boolean[] visited = new boolean[n];

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (visited[i])
                continue;

            q.offer(i);
            visited[i] = true;

            List<Character> ch = new ArrayList<>();
            List<Integer> index = new ArrayList<>();

            while (!q.isEmpty()) {
                int a = q.poll();

                index.add(a);
                ch.add(s.charAt(a));

                for (int b : arr[a]) {
                    if (visited[b])
                        continue;

                    q.offer(b);
                    visited[b] = true;

                }

            }
            Collections.sort(index);
            Collections.sort(ch);

            for (int x = 0; x < index.size(); x++) {
                str[index.get(x)] = ch.get(x);
            }

        }
        return new String(str);
    }
}