class Solution {        
    private String[] digitToChar = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    private List<String> res = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty())
            return res;
        dfs(0,"", digits);
        return res;       
    }

    private void dfs(int i, String curr, String digits) {
        if(curr.length()==digits.length()) {
            res.add(curr);
            return;
        }

        String chars = digitToChar[digits.charAt(i)-'0'];
        for( char c : chars.toCharArray()) {
            dfs(i+1, curr+c, digits);
        }
    }
}
