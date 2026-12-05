import java.util.Arrays;
class MovesZerosTOEnd{
    public static void main(String[] args) {
        int[] arr1 = {1,6,0,4,0,3,5,0};
        int[] arr2 ={2,0,0,1,0,4,8,2,5};
        System.out.println(Arrays.toString(MoveZerosEnd(arr1)));
        System.out.println(Arrays.toString(MoveZerosEnd(arr2)));


        
    }
    public static int[] MoveZerosEnd(int[] nums)
    {
        int j=0;
        int i=0;
        for(i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            {
                nums[j] = nums[i];
                j++;
            }
        }
        while(j<nums.length)
        {
            nums[j]=0;
            j++;
        }
        return nums;

    }
}