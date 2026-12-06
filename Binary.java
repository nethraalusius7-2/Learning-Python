import java.util.*;

class Binary
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a[]={10,20,30,40,50};
        int n=sc.nextInt(), l=0, h=4;

        while(l<=h)
        {
            int m=(l+h)/2;

            if(a[m]==n)
            {
                System.out.println("Found at "+m);
                return;
            }
            if(a[m]<n)
                l=m+1;
            else
                h=m-1;
        }
        System.out.println("Not found");
    }
}