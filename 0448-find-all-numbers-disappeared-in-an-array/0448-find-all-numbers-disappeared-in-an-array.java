class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length;
        BitSet seen=new BitSet(n+1);
        for(int num:nums) seen.set(num);
        List<Integer>missing=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(!seen.get(i)){
                missing.add(i);
            }
        }
        return missing;
    }
}