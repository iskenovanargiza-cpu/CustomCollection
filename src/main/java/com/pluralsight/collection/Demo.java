package com.pluralsight.collection;

import java.time.LocalDate;

public class Demo {
    public static void main(String[] args) {
        FixedList <Integer> n = new FixedList<>(3);
        n.add(10);
        n.add(3);
        n.add(92);
        n.add(43);

        System.out.println(n.getItems());

        FixedList < LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
//        dates.add(15);





    }


}
