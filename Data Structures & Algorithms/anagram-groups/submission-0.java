class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        int n = strs.length;
        for(String s: strs){
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String str = new String(ch);

            if(map.get(str)!=null){
                List<String> l = map.get(str);
                l.add(s);
                map.put(str, l);
            }else{
                 List<String> l = new ArrayList<>();
                 l.add(s);
                map.put(str, l);
            }
            
        }
        for(String s : map.keySet()){
            res.add(map.get(s));
        }
        return res;
        
    }
}
