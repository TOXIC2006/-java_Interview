package Stream.Question;

import java.util.*;
import java.util.stream.Collectors;

public class Q5_Q10 {
    public static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("Food", 100),
                new Transaction("Food", 200),
                new Transaction("Food", 150),
                new Transaction("Shopping", 300),
                new Transaction("Shopping", 250),
                new Transaction("Shopping", 100),
                new Transaction("Utilities", 400),
                new Transaction("Utilities", 300),
                new Transaction("Entertainment", 500),
                new Transaction("Entertainment", 200),
                new Transaction("Travel", 700),
                new Transaction("Travel", 300)
        );

        List<String> st= new ArrayList<>(Arrays.asList("Riya" ,
                "Ankit", "Rina", "Reshma"));
      Optional<String>ans=st.stream().max(Comparator.comparing(x->x.length()));
        System.out.println(ans.get());
            Map<String, Integer> pricewise=transactions.stream()
                        .collect(
                    Collectors.groupingBy(x->x.getFood(),
                    Collectors.summingInt(x->x.getPrice())));

            System.out.println(pricewise);
        List<Integer> l1=new ArrayList<>(Arrays.asList(1,2,3,4));
        List<Integer> l2=new ArrayList<>(Arrays.asList(2,3,4,5,6,7,8));
        l1.stream().
                filter(x->l2.contains(x)).
                forEach(System.out::print );

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3, 4),
                Arrays.asList(3, 4, 5, 6),
                Arrays.asList(7, 8, 1, 2),
                Arrays.asList(9, 10, 5, 6),
                Arrays.asList(11, 12, 7, 8)
        );
       listOfLists.
               stream().
               flatMap(list->list.stream())
               .distinct().forEach(s->System.out.print(s+"|") );
        }



}
