package Stream.parllelstream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class test {
    public static void main(String[] args) {
        List<String> name = new ArrayList<>(Arrays.asList("Riya" ,
                "Ankit", "Rina", "Reshma"));
        name.parallelStream().filter(s->s.startsWith("R")).forEach(s->System.out.println(s));
    }
}
