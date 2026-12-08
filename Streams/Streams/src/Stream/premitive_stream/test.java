package Stream.premitive_stream;

import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class test {
    public static void main(String[] args) {
        IntStream st=IntStream.range(1,10);
        st.forEach(System.out::println);
        OptionalDouble av=st.average();
        System.out.println(av.getAsDouble());
    }
}
