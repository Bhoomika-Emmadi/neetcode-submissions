class Solution {
    public boolean checkInclusion(String s1, String s2) {
       
        int n1 = s1.length(), n2 =s2.length();
        if(n1>n2) return false;
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for(int i=0;i<n1;i++){
            char ch = s1.charAt(i);
            map1.put(ch, map1.getOrDefault(ch,0)+1);
        }
        int s=0, e=0;
        
        while(e<n2){
            char ch_e = s2.charAt(e);
            char ch_s = s2.charAt(s);
            //check if ch part of s1
            if(map1.get(ch_e) == null){
                map2.clear();
                s=e+1;
                
            }else{ // if its part
                //check if the window is within the range
                // insert
                map2.put(ch_e, map2.getOrDefault(ch_e, 0)+1);
                if(e-s+1 == n1){ // if window size is equal 
                    if(map2.size() == map1.size()){
                        if(checkMapsEquality(map1,map2)){
                            return true;
                        }
                    }else{ //move the window
                        map2.put(ch_s, map2.get(ch_s)-1);
                        s++;
                    }
                }else if(map2.get(ch_e) > map1.get(ch_e)){
                    map2.put(ch_s, map2.get(ch_s)-1);
                    s++;
                }
            }
            e++;
        }
        return false;
    }

    boolean checkMapsEquality(Map<Character, Integer> m1, Map<Character, Integer> m2){
        for(char key: m1.keySet()){
            if(m1.get(key) != m2.get(key)){
                return false;
            }
        }
        return true;
    }
}
