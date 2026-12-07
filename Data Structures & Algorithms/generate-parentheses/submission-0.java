class Solution {
    public List<String> result = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        int open = 0;
        int closed = 0;
        StringBuilder sb = new StringBuilder();
        dfs(n,res,0,0,sb);
        return res;
    }

    public void dfs(int n, List<String> res, int open, int closed, StringBuilder sb) {
        if(open == closed && open == n) {
            res.add(sb.toString());
            return;
        }
        if(open < n) {
            sb.append('(');
            dfs(n, res, open+1, closed, sb);
            sb.deleteCharAt(sb.length()-1);
        }

        if(closed < open) {
            sb.append(')');
            dfs(n, res, open, closed+1, sb);
            sb.deleteCharAt(sb.length()-1);
        }          
    }
}
