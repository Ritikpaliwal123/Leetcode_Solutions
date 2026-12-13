class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        int freq[]=new int[1000001];
        for(int i=0;i<nums.length;i++){
        freq[nums[i]]++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]>1){
           list.add(i);
            }
        }
        return list;
    }
}