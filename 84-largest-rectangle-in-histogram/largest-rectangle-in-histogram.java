class Solution {
    public int largestRectangleArea(int[] arr) {
        int n = arr.length;
        int[] nsm = new int[n];
        Stack<Integer> st = new Stack<>();
        nsm[n-1] = n;
        st.push(n-1);
        for(int i=n-2; i>=0; i--){
            while(st.size()>0 && arr[st.peek()] >= arr[i]) st.pop();
            if(st.size()==0) nsm[i] = n;
            else nsm[i] = st.peek();
            st.push(i);
        }
        while(st.size()>0) st.pop();

        int[] psm = new int[n];
        psm[0] = -1;
        st.push(0);
        for(int i=0; i<n; i++){
            while(st.size()>0 && arr[st.peek()] >= arr[i]) st.pop();
            if(st.size()==0) psm[i] = -1;
            else psm[i] = st.peek();
            st.push(i);
        }
        int maxarea = 0;
        for(int i=0;i<n;i++){
            int area = arr[i] * (nsm[i]-psm[i]-1);
            maxarea = Math.max(maxarea,area);
        }
        return maxarea;
    }
}