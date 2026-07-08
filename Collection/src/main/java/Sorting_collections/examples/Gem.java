package Sorting_collections.examples;

import javax.naming.Name;
import java.util.Comparator;

public class Gem implements Comparable<Gem>{
    private String name;
    private int weight;

    public Gem (String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return name + " (" + weight + "ct)";
    }

    @Override
    public int compareTo(Gem o) {
        return Integer.compare(this.weight, o.weight);
    }


}
