

class Solution {
    public String minWindow(String s, String t) {

        int n1 = s.length(), n2 = t.length();

        if(n1<n2) return "";
        String result = new String();

        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for(char ch: t.toCharArray()){
            map1.put(ch, map1.getOrDefault(ch, 0)+1);
        }

        int start = -1, minLength = Integer.MAX_VALUE, minStart=-1;

        for(int e=0; e<n1;e++){
            
            char ch_e = s.charAt(e);
            if(map1.containsKey(ch_e)){
                if(start == -1){
                    start = e;
                }

                map2.put(ch_e, map2.getOrDefault(ch_e, 0)+1);
                
                while(checkMapsEquality(map1,map2)){
                    if(minLength > e-start+1) minStart = start;
                    minLength = Math.min(minLength, e-start+1);
                    
                    
                    map2.put(s.charAt(start), map2.get(s.charAt(start)) -1);
                    start++;

                    while(start<e && !map1.containsKey(s.charAt(start))){
                        start++;
                    }
                }

            }
        }
        
        return minLength == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart+minLength);
        
    }

    boolean checkMapsEquality(Map<Character, Integer> map1,Map<Character, Integer> map2){

        for(char key: map1.keySet()){
            if(map2.getOrDefault(key, 0)< map1.get(key)){
                return false;
            }
        }
        return true;
    }
}
