package dev.vipulreddypalakala;
import java.util.*;
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of elements:");
        int n = sc.nextInt();
        int[] a= new int[n];
        int max=99999999;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter Element " + (i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            if(max>a[i])
            {
                max=a[i];
            }
        }
        System.out.println("Smallest of given numbers is " + max);
    }
}
