package JavaOopsTest;

import java.util.ArrayList;

public class ArrayLists {

    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<String>();

        cities.add("Chennai");
        cities.add("Bangalore");
        cities.add("Coimbatore");
        cities.add("Salem");
        cities.add("Madurai");

        String search = "Chennai";

        if (cities.contains(search)) {
            System.out.println("City is Present");
        } else {
            System.out.println("City is Not Present");
        }
    }
}
