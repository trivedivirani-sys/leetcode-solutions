
class Solution {
    public List<String> letterCombinations(String digits) {

        if (digits.length() == 0) return new ArrayList<>();

        String[] map = {"", "", "abc", "def", "ghi",
                        "jkl", "mno", "pqrs", "tuv", "wxyz"};

        List<String> ans = new ArrayList<>();
        ans.add("");

        for (char d : digits.toCharArray()) {
            List<String> temp = new ArrayList<>();

            for (String s : ans) {
                for (char c : map[d - '0'].toCharArray()) {
                    temp.add(s + c);
                }
            }

            ans = temp;
        }

        return ans;
    }
}
