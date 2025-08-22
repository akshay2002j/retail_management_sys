package com.retiler_management_system.utility;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class FunctionalInterface {


    public static void main(String[] args) {
        List<String > list = new ArrayList<>();
        list.add("Hello");
        list.add("World");
        list.add("!");
        list.add("Hi");
        list.add("hey");
    //1.Consumer: -can take multiple object list
        //MethodReferencing
       // Consumer<List<String>> consumer = System.out::println;
        //        Consumer<List<String>> consumer = (greet)->{
        //            System.out.println(greet);
        //        };

        //        BiConsumer<String,String> consumer2 = (greet, greet2)->{
        //
        //            if (greet.equals(greet2) ){
        //                System.out.println(greet);
        //            }
        //
        //        };
        //        consumer2.accept(list.get(0),list.get(1));

    //2. Predicate :- requires one objet at one time to check
        //        Predicate<String> predicate = (greet)->{
        //            if(greet.equals("Hello")){
        //                System.out.println("Hello");
        //                return true;
        //            }
        //            return false;
        //        };
        //
        //        predicate.test(list.get(0));

    //3.Function :-requires one objet at one time to check and return

//        Function<String,String> function = (greet) ->{
//            System.out.println(greet.equals("Hello"));
//            return greet;
//        };
//
//        function.apply(list.get(0));

    //4 Supplier : - takes one parameter at one time and return result

        Supplier<String> supplier = () -> list.get(0);

        System.out.println(supplier.get());
    }
}
