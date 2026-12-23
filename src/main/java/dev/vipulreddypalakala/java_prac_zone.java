package dev.vipulreddypalakala;
import java.util.*;
public class java_prac_zone {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] even;
        int[] odd;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter number " +(i+1));
            a[i]=sc.nextInt();
        }
        int j=0;
        for(int i=0;i<n;i++)
        {
            if(a[i]%2==0)
            {
                for(int j=0;a[i]%2==0;j++)
                {
                    even[i]=a[i];
                }
            }
            else
            {
                while(a[i]%2!=0)
                {
                    odd[j++]=a[i]
                }
            }
        }

    }
}
