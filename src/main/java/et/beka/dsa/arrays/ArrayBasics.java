package et.beka.dsa.arrays;

public class ArrayBasics {

    public static void main(String[] args) {

        int[] arr = new int[5];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;

//        for (int value : arr) {
//            System.out.println(value);
//        }
        for (int j : arr) {
            System.out.println(j);
        }
    }
}