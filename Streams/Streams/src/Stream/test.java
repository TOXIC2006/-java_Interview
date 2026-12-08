package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class test {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
        list.stream().forEach(s->System.out.print(s+" "));
        System.out.println();
        list.stream().filter(s->s%3==0).forEach(s->System.out.print(s+" "));
        System.out.println();
        list.stream().forEach(s->System.out.print(s*s+" "));
        System.out.println();
        System.out.println("map");
        list.stream().map(s->s*s).forEach(s->System.out.print(s+" "));
        System.out.println();
        list.stream().map(s->s*s).filter(s->s%2==0).forEach(s->System.out.print(s+" "));


    }
}
