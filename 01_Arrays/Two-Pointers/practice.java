
class practice {
    public static void main(String[] args)
    {
        int[] arr = {2,2,1,3,2,1};
        int target =3;
        int k = 2;
        System.out.print("Count of the Target Found is "+ gettarget(arr,k,target));
    }
    public static int gettarget(int[] arr,int window ,int target)
    {
        int count =0;
        int sum ;
        int k = window;
        for(int i=0;i<=(arr.length-k);i++)
        {
            sum =0;
            for(int j=i;j<(k+i);j++)
            {

                sum+=arr[j];
            }
            if(sum==target)
            {
                count++;
            }

        }

     return count;
    }
}
