package arry;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        arrays arr =new arrays();
        int []a= new int[5];
        arr.input(a);
        arr.traversal(a);


        int []a2={4,7,3,8,9};
        arr.shift_lift_delete(a2,1);
        arr.traversal(a2);
        int []numbers2={2,6,7,9,19,10};
        Arrays.sort(numbers2);
        int result =arr.binarysearch(numbers2,6,0,numbers2.length);
       // arr.reverse_traversal(a2);
       // for (int i=0; i<a2.length;i++)
       // System.out.println(a2[i]);
      //  for (int e:a)
        //    System.out.println(e);
      //  System.out.println(Arrays.toString(a2));
    }

}
