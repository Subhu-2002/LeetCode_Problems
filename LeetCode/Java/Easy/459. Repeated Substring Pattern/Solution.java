class Solution {
    public boolean repeatedSubstringPattern(String s) {
        StringBuilder str = new StringBuilder(s + s);

        str.deleteCharAt(0);
        str.deleteCharAt(str.length() - 1);

        return str.indexOf(s) == -1 ? false : true;
    }
}