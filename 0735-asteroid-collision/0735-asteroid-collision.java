class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        for(int a: asteroids){
            boolean alive =true;
            while(alive && a<0 && !st.isEmpty() && st.peek()>0){
                int top = st.peek();
                if(top<-a){
                    st.pop();
                }
                else if(top ==-a){
                    st.pop();
                    alive = false;
                }
                else{
                    alive = false;
                }
            }
            if(alive) st.push(a);
        }
        int[] res  = new int[st.size()];
         for (int i = res.length - 1; i >= 0; i--) res[i] = st.pop();
    return res;
    }
}