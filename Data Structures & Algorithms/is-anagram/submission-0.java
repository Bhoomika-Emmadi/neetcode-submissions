class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }
        int[] c = new int[26];
        for(int i=0;i<s.length();i++){
            c[s.charAt(i) - 'a' ]++;
        }
        for(int i=0;i<t.length();i++){
            int temp = t.charAt(i) - 'a' ;
            c[temp]--;
            if(c[temp] <0){
                return false;
            }
        }
        for(int i : c){
            if(i!=0){
                return false;
            }
        }
        return true;

    }
}
