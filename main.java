package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Arrayss arr=new Arrayss();
        int []numbers=new int[5];
        numbers[2]=9;
        int []numbers2={2,6,38,7,9,1,20,33};
        Arrays.sort(numbers2);
        arr.traversal(numbers2);

    //System.out.println("Enter elemnts");
       //arr.delete(numbers2,3);
       //arr.traversal(numbers);
       //arr.input(numbers);
       //arr.update(numbers2,6,99);
       //arr.delete(numbers2,2);
       //arr.traversal(numbers2);
       //arr.reverse_traversal(numbers2);
       //arr.shift_left_delete(numbers2,1);
       //arr.LinerSeaech(numbers2,38);
      // int result=arr.LinerSeaech(numbers2,38);
      // if (result!=1)
      //  System.out.println("found at index: "+result);
      // else
      //     System.out.println("value not found");



        int result=arr.binarySearch(numbers2,7,0,numbers2.length-1);
        if (result!=1)
            System.out.println("found at index: "+result);
        else
            System.out.println("value not found");



        

    }
    }











