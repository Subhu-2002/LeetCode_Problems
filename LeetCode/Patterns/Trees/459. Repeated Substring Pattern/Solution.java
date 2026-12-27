class Solution {
    public boolean repeatedSubstringPattern(String s) {
        StringBuilder str = new StringBuilder(s + "" + s);

        while(str.length() > s.length()) {
            str.deleteCharAt(0);
            str.deleteCharAt(str.length()-1);

            if(str.indexOf(s) == -1)
                return false;
        }

        return true;
    }
}