package Sorting_collections.syntax;

public class Test implements Comparable<Test> {
    int num;

    public Test (int num) {
        this.num = num;
    }

    @Override
    public int compareTo(Test o) {
        if ( this.num < o.num)  {
            return -1; //текущее чилсо меньше двигаем вперёд
        } else if ( this.num > o.num) {
            return 1; //текущее число больше, двигаем назад
        } else {
            return 0; // одинаковые
        }
    }

    // Для чисел вместо длинного if-else программисты часто пишут
    // встроенный метод Java: Integer.compare(this.num, o.num); — он делает ровно то же самое.

    public int compareToPractical(Test o){
        return Integer.compare(this.num, o.num);
    }

    
}
