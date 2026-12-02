
class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for (String op : operations) {
            switch (op) {
                case "+":
                    int last = st.pop();
                    int secondLast = st.peek();
                    st.push(last);
                    st.push(last + secondLast);
                    break;

                case "D":
                    st.push(st.peek() * 2);
                    break;

                case "C":
                    st.pop();
                    break;

                default:
                    st.push(Integer.parseInt(op));
            }
        }
        int sum = 0;
        while (!st.isEmpty()) {
            sum += st.pop();
        }
        return sum;
    }
}
