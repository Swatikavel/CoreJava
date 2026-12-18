package collection;
import java.util.*;

public class SortDemo {
        record Emp(int id,String name,double salary)implements Comparable<Emp>{
            public int compareTo(Emp o){return Integer.compare(id, o.id); }
            public String toString(){return id +"-"+ name;}
        }
    public static void main(String[] args) {
            List <Emp>list=new ArrayList<>(List.of(  new Emp(3, "Meena", 90000),
                    new Emp(1, "Arun", 70000),
                    new Emp(2, "Kiran", 70000)));
            Collections.sort(list);
        System.out.println(list);
        list.sort(Comparator.comparingDouble(Emp::salary).reversed().thenComparing(Emp::name));
        System.out.println(list);
    }
}
