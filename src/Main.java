/*This program is use to find out  the signle repeated element from the array

        here we used XOR(^) operator concept*/


public class Main {


    public static void main(String[] args) {


        int arr[]={2,3,4,5,3,4,5};

//        Declearing  variable for storing single repeated element
        int res=arr[0];

        for (int i=1;i<arr.length;i++){

            res=res^arr[i];
        }

        System.out.println("Single repeated element is :"+res);
    }
}