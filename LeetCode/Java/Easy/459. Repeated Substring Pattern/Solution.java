class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int len = s.length();
        String str = "";
        for(int i=0; i<len-1; i++) {
            str += s.charAt(i);
            
            if(len % str.length() != 0)
                continue;
            
            if(isSame(s, str, str.length()))
                return true;
        }
        
        return false;
    }
    
    public boolean isSame(String org, String cpy, int len) {        
        for(int i=len; i<org.length(); i+=len) {
            if(!cpy.equals(org.substring(i, i+len)))
                return false;
        }
        
        return true;
    }
}