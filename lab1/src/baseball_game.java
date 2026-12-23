import java.util.Stack;

public class baseball_game {
    public int callPoints(String[]  operations) {
        Stack<Integer> st = new Stack<>();
        for(String op : operations) {
            if(op.equals("C")) {
                st.pop();
            } else if(op.equals("D")) {
                st.push(st.peek()*2);
            } else if (op.equals("+")) {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a+b);
            } else st.push(Integer.parseInt(op));
        }
        int ans = 0;
        while(!st.empty()) ans += st.pop();
        return ans;
    }

    public static void main(String[] args) {
        String[] ops = {"5", "2", "C", "D", "+"};
        System.out.println(new baseball_game().callPoints(ops));  // expected: 30
    }
}
