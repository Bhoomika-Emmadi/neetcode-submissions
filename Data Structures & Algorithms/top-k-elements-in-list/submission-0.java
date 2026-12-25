class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        int[] res = new int[k];

        for(int n: nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }

        List<List<Integer>> list = new ArrayList<>();

        for(int i: map.keySet()){
            List<Integer> l = new ArrayList<>();
            l.add(i);
            l.add(map.get(i));
            list.add(l);
        }

        list.sort((a,b) ->  b.get(1) - a.get(1));

        for(int i=0;i<k;i++){
            res[i] = list.get(i).get(0);
        }
        return res;





        
    }
}
