class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        Set<Integer> set = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        Map<Integer, Integer> map = new HashMap<>();


        for(int i=0;i<n;i++){
            
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
            
        }

        Arrays.sort(nums);

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int a = nums[i];
                int b = nums[j];
                int target = 0-a-b;
                if(map.get(target)!=null){
                    if(target == a && target == b){
                        if(map.get(a)>2){
                            List<Integer> li = saveAns(a, b, target);
                            if(!ans.contains(li)){
                                ans.add(li);
                            }
                        }else{
                            continue;
                        }
                    }
                    if( (target!=a && target!=b )
                    || (target == a && map.get(a)>1) 
                    || (target == b && map.get(b)>1)
                    ){
                        List<Integer> li = saveAns(a, b, target);
                        if(!ans.contains(li)){
                            ans.add(li);
                        }
                    }

                }
                
            }
        }
        return ans;
    }

    List<Integer> saveAns(int a, int b, int c){
        List<Integer> l = new ArrayList<>();
        l.add(a);
        l.add(b);
        l.add(c);
        Collections.sort(l);
        return l;
    }
}
