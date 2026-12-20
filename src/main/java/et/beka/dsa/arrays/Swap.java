package et.beka.dsa.arrays;

public class Swap {
    public static void main(String[] args){

        int[] arr = {1, 3, 23, 9, 18};

        swap(arr,1,3);

        System.out.println(arr[2] + " " + arr[3]);    }

    static void swap(int[] arr, int index1, int index2){
        int temp = arr[index1];

        arr[index1] = arr[index2];
        arr[index2] = temp;


    }
}
