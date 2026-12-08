package Stream.otherStream_Meth;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class test {
    public static void main(String[] args) {
        ArrayList list = new ArrayList(Arrays.asList(1, 2, -3, 4, -5, 6, 78, 8, -9, 1));
        List<String> name = new ArrayList<>(Arrays.asList("Riya" ,
                "Ankit", "Rina", "Reshma"));
        Optional<String> x= name.stream().filter((s)->s.startsWith("A")  ).findFirst();
        System.out.println(x.get());
        //anymatach return false
        boolean y= name.stream().anyMatch(s->s.startsWith("A"));
//        nonmatc()
        System.out.println(y);
        list.stream().sorted().forEach(s->System.out.print(s+"|"));
    }
}
