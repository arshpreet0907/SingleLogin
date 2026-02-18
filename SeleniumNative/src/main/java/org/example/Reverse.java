package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Reverse {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(3);
        list.add(13);
        list.add(32);
        list.add(23);
        list.add(8);
        list.add(56);
        list.add(1289);
        list.add(956);


        System.out.println(list);

        list.sort((a,b )-> b-a );


        System.out.println(list);


    }
}
