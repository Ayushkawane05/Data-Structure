class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st = new Stack<>();

        for (int num : nums) {
            if (st.isEmpty())
                st.push(num);

            else if (num >= 0)
                st.push(num);
            else {
                if (st.peek() < 0) {
                    st.push(num);
                    continue;
                }

                while (st.size() > 0 && st.peek() > 0 && st.peek() < Math.abs(num)) {
                    st.pop();
                }
                if (st.size() > 0 && st.peek() > 0 && st.peek() == Math.abs(num)) {
                    st.pop();
                } else if (st.isEmpty() || st.peek() < 0)
                    st.add(num);
            }
        }
        int[] ans = new int[st.size()];
        int i = st.size() - 1;
        while (!st.isEmpty()) {
            ans[i--] = st.pop();
        }
        return ans;
    }
}