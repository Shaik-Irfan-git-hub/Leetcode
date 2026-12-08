class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();
        
        generator(nums , 0 ,list , result);

        return result;
    }
    public static void generator(int[] nums ,int index , List<Integer> list , List<List<Integer>> result){
        if(index==nums.length){
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        generator(nums , index+1 , list,result);
        list.remove(list.size()-1);
        generator(nums , index+1 , list , result);

    }
}