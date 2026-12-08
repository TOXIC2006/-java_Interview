package Stream.Question;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class Q1_Q5 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,6,2,34,3,34,3,3,4,5,6,7));
        List<Integer> sr=  list.stream()
                .distinct().
                sorted(Comparator.reverseOrder()).
                collect(Collectors.toList());
        System.out.println(sr);

       List<Integer> odd_sqr= list.stream().
               filter(s->s%2!=0).
               map(x->x*x).
               collect(Collectors.toList());
        System.out.println(odd_sqr);

      List<Integer> fst =list.stream()
              .skip(1).limit(2)
              .collect(Collectors.toList());
        System.out.println(fst);
        //secound  highest number
        Optional<Integer> s= list.stream().
                distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1).
                findFirst();
        if(!s.isPresent()){
            System.out.println("Not found");
        }
        System.out.println(s.get());

        //split list into even and odd
       Map<Boolean,List<Integer>> ans=list.stream().
                collect(
                Collectors.partitioningBy(x->x%2==0));
       System.out.println(ans);

    }
}
