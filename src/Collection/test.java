package Collection;

import java.util.*;

public class test {
    public static void main(String[] args) {
        List<Integer>list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        ListIterator<Integer> itr = list.listIterator();
        while(itr.hasNext()){
            System.out.print(itr.next());

        }
        list.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        System.out.print(list);

    }
}
