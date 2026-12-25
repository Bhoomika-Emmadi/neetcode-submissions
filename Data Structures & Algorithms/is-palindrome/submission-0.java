class Solution {
    public boolean isPalindrome(String s) {
        int st=0, n = s.length(), e=n-1;

        while(st<e){
            while(!checkIsAlphaNumeric(s.charAt(st)) && st<e){
                st++;
            }
            while(!checkIsAlphaNumeric(s.charAt(e)) && st<e){
                e--;
            }
            if(Character.toLowerCase(s.charAt(st)) !=  Character.toLowerCase(s.charAt(e))){
                // System.out.println(s.charAt(st) +": "+  s.charAt(e)+", ");
                return false;
            }
            st++;
            e--;
        }
        return true;
        
    }
    boolean checkIsAlphaNumeric(char e){
        return ((e >= 'a' &&  e <= 'z')
            || (e >= 'A' && e <= 'Z') || ( e >= '0' && e <= '9'));
    }
}
