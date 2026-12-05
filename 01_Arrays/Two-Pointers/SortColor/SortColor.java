import java.util.Arrays;
class SortColor{
    public static void main(String[] args)
    {
        int [] color ={0,1,0,2,0,1,1,2};
        System.out.print(Arrays.toString(SortColour(color)));
    }
    public static int[] SortColour(int[] colour)
    {
        int mid = 0;
        int left = 0;
        int high = colour.length-1;
        
        while(mid<=high)
        {
            if(colour[mid]==0)                      
            {
                int temp = colour[mid];
                colour[mid] = colour[left];
                colour[left] = temp; 
                mid++;
                left++;
            }
            else if(colour[mid]==2)
            {

             int temp = colour[mid];
             colour[mid] = colour[high];
             colour[high] = temp;
             high--;

            }
            else
            {
                mid++;
            }            
        }
        return colour;
    }
}