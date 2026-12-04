
import java.util.Arrays;
import java.util.HashMap;

class TwoSum{
    public static void main(String[] args)
    {
        int[] nums1 = {2,7,11,15} ;
        int target1= 9;
        int[] nums2 = {3,2,4};
        int target2 = 6;
        System.out.println(Arrays.toString(twoSum(nums1,target1)));
        System.out.println(Arrays.toString(twoSum(nums2,target2)));
    }
    public static int[] twoSum(int[] arr,int target)
    {
        if(arr.length==0) return new int[] {};
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++)
        {
            int compliment = target - arr[i];
            if(map.containsKey(compliment))
            {
                return new int[] {map.get(compliment),i};
            }
            map.put(arr[i],i);
        }
        return new int[] {};
    }
}