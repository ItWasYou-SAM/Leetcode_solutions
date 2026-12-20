class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> st = new ArrayDeque<>();
        for(String op:operations){
            switch(op){
            case "+": {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a+b);
                break;
            }
            case "D": { st.push(2* st.peek());
                    break;}
            case "C": {
                st.pop();
                break;
            }
            default: st.push(Integer.parseInt(op));
            }
        }
         int sum = 0; for (int x : st) sum += x;
    return sum;
    }
}