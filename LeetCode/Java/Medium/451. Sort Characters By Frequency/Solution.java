class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char i : s.toCharArray()){
            if(map.containsKey(i)){
                map.put(i, map.get(i)+1);
                continue;
            }
            map.put(i, 1);
        }

        int maxFreq = 0;
        for(int i : map.values()){
            maxFreq = Math.max(maxFreq, i);
        }

        String res = "";
        for(int i=maxFreq; i>=1; i--){
            for(char ch : map.keySet()){
                if(i==map.get(ch)){
                    for(int j=0; j<i; j++){
                        res += ch;
                    }
                }
            }
        }

        return res;
    }
}