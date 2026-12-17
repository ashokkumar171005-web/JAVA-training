import java.util.Arrays;
class Solution {
    public static int removeDuplicates (int[] nums){
        int k =1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!= nums[k-1]){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
    public static void main(String[] args){
    int[] nums={1,1,2};
        int k= removeDuplicates(nums);

          System.out.print("Unique count: "+k);
         System.out.print("Array:"+ 
         Arrays.toString(nums));
    }
}
      