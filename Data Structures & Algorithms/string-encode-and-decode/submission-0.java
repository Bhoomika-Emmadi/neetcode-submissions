class Solution {

    public String encode(List<String> strs) {
        StringBuffer s = new StringBuffer();
        for(String str: strs){
            for(char ch : str.toCharArray()){
                s.append((char)(ch+10));
            }
            s.append(" ");
        }
        // System.out.println("s: "+s);
        return s.toString();

    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        StringBuffer sb = new StringBuffer();

        for(char ch: str.toCharArray()){
            if(ch == ' '){
                list.add(sb.toString());
                sb.delete(0,sb.length());
                continue;
            }
            sb.append((char)(ch-10));
        }
        return list;

    }
}
