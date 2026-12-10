class Solution {
    public int lengthOfLIS(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(res.isEmpty() || res.get(res.size()-1)<nums[i]){
                res.add(nums[i]);
            }else{
                int index = replaceIndex(res, nums[i]);
                res.set(index,nums[i]);
            }
        }
        return res.size();
    }

    public int replaceIndex(List<Integer>res, int n){
        int L=0,R=res.size()-1;
        while(L<=R){
            int m = (L+R)/2;
            if(res.get(m)==n) return m;
            else if(res.get(m)<n) L=m+1;
            else R=m-1;
        }
        return L;
    }
}