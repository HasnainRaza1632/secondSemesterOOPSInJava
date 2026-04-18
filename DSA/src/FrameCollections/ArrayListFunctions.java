package FrameCollections;

import java.util.ArrayList;

public class ArrayListFunctions {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        //Add functions in array list
        list.add(1);
        list.add(2);
        list.add(3);

        //Get function in arraylist

        int element = list.get(0);

        //remove Function in arraylist

        list.remove(0);

        //set function in ArrayList

        list.set(1,1);

        System.out.println(list);
        System.out.println(element);
    }
}
