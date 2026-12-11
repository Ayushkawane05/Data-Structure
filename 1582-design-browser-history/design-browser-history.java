class BrowserHistory {
    Stack<String> st;
    Stack<String> bt;

    public BrowserHistory(String homepage) {
        st = new Stack<>();
        st.push(homepage);
        bt = new Stack<>();

    }

    public void visit(String url) {
        st.push(url);
        bt = new Stack<>();
    }

    public String back(int steps) {
        while (steps > 0 && st.size() > 1) {
            bt.push(st.pop());
            steps--;
        }
        return st.peek();
    }

    public String forward(int steps) {
        while (steps > 0 && !bt.isEmpty()) {
            st.push(bt.pop());
            steps--;
        }
        return st.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */