class TrappingRainWater {
    public static void main(String[] args)
    {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.print(UnitofWater(height));

    }
    public static int UnitofWater(int[] height)
    {
        int leftmax =0;
        int rightmax =0;
        int l =0,r = height.length-1;

        int ans = 0;
        while(l<r)
        {
           leftmax = Math.max(leftmax,height[l]);
           rightmax = Math.max(rightmax,height[r]);
           
           if(leftmax<rightmax)
           {
            ans+=leftmax - height[l];
            l++;

           }
           else 
           {
            ans+= rightmax- height[r];
            r--;
           }
        }

     return ans;
    }
    
}
