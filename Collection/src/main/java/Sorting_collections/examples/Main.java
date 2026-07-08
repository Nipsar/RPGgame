package Sorting_collections.examples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        List<Gem> chest = new ArrayList<>();

        chest.add(new Gem("Diamond", 10));
        chest.add(new Gem("Ruby", 5));
        chest.add(new Gem("Emerald", 15));

        System.out.println("До сортировки: " + chest);

        Collections.sort(chest);
        System.out.println("После сортировки" + chest);

        Comparator<Gem> nameComparator = new Comparator<Gem>() {
            @Override
            public int compare(Gem o1, Gem o2) {
                return o1.getName().compareToIgnoreCase(o2.getName());
            }
        };

        Collections.sort(chest, nameComparator);
        System.out.println("По имени: " + chest);


    }
}
