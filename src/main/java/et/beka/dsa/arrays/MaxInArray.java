package et.beka.dsa.arrays;

public class MaxInArray {
    public static void main(String[] args){

        int[] arr = {1,3,23,9,18,25};

        System.out.println(max(arr));

    }

    private static int max(int[] arr) {

        int mymax = arr[0];
        for(int i = 0; i < arr.length ; i++){
            if(mymax < arr[i ]){
                mymax = arr[i];
            }
        }
        return mymax ;
    }
}
