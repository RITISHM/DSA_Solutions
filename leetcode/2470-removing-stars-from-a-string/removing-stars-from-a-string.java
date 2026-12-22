class Solution {
    public String removeStars(String s) {
        Stack <Character> st = new Stack<>();
        for(char i : s.toCharArray()){
            if(i == '*'){
                st.pop();
            }
            else st.push(i);
        }

        StringBuilder res = new StringBuilder();
        while(!st.isEmpty()){
            res.append(st.pop());
        }
        res.reverse();
        return res.toString();
    }
}