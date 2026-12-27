package arry;

import java.util.Scanner;

public class arrays {
    Scanner scanner = new Scanner(System.in);

    public void traversal(int[] a) {
        for (int i = 0; i < a.length; i++)
            System.out.println("index[" + i + "]=" + a[i]);
    }

    public void reverse_traversal(int[] a) {
        for (int i = a.length - 1; i >= 0; i--)
            System.out.println("index[" + i + "]=" + a[i]);
    }

    public void input(int[] a) {
        System.out.println("Enter " + a.length + "elements");
        for (int i = 0; i < a.length; i++)
            a[i] = scanner.nextInt();

    }

    public void update(int[] a, int index, int nvlue) {
        if (index < 0 || index >= a.length)

            System.out.println("index not found ");
        else {
            a[index] = nvlue;
        }
    }

    public void delete(int[] a, int index) {
        if (index < 0 || index >= a.length)
            System.out.println("index not found  ");
        else {
            a[index] = 0;
        }
    }

    public void shift_lift_delete(int[] a, int index) {
        if (index < 0 || index >= a.length) {
            System.out.println("index not found  ");
            return;
        } else {
            for (int i = index; i < a.length - 1; i++)
                a[i] = a[i + 1];
        }


        a[a.length - 1] = Integer.MIN_VALUE;
    }

    public int binarysearch(int[] a, int svalue, int findex, int lindex) {
        while (findex <= lindex) {
            int mid = (findex + lindex) / 2;
            if (svalue == a[mid])
                return mid;
            if (svalue > a[mid])
                findex = mid + 1;
            if (svalue < a[mid])
                lindex = mid - 1;

        }
        return -1;

    }


}