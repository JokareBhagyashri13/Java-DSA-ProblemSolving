import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
class ThreeSum {
    public static void main(String[] args) {
        int[] nums1 = {-1,0,1,2,-1,-4};
        int[] nums2 = {0,0,0};
        List<List<Integer>> ans1 = threesum(nums1);
        List<List<Integer>> ans2 = threesum(nums2);

        System.out.println(ans1);
        System.out.print(ans2);
        
    }
    public static List<List<Integer>> threesum(int[] nums)
    {
        List<List<Integer>> result = new ArrayList<>();
        if(nums.length<3||nums==null) return new ArrayList<>();
        Arrays.sort(nums);
        
        for(int i=0;i<nums.length-2;i++)
        {
            int left = i+1;
            int right = nums.length-1;
            int sum = 0;
            if(i>0 && nums[i]==nums[i-1]) continue;
            while(left<right)
            {
                sum = nums[i] + nums[left]+ nums[right];
                if(sum==0)
                {
                    
                result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                left++;
                right--;
                }
                else if(sum<0)
                {
                    left++;
                }
                else
                {
                    right--;
                }

            }
        }
        return new ArrayList<>(result);

    }

    
}
