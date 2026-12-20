package et.beka.dsa.arrays;

import java.util.ArrayList;

public class ArrayListimp {

     static void main(String[] args){

        ArrayList<String> name = new ArrayList<>();

        name.add( "Beka");
        name.add( "Beka2");
        name.add( "Beka3");
        name.add( "Beka4");

        name.set(2,"Beka Aman");
        for(String num : name){
            System.out.println(num);
        }


    }
}
