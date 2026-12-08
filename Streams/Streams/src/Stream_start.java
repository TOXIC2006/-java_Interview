import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Stream_start {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
// Predicate
        Predicate<Integer> p1=(numa)->{
            return numa%3==0;// or if else condition
        };
        Predicate<Integer> p=(num)-> num%2==0;// single  line
//Function
        Function<Integer, Integer> f1= (num)->num*num;// return square
        Function<Integer,Boolean> f2= (num)->{
            //prime
            int count=0;
            for(int i=0;i<=num;i++){
                if(num%i==0){
                    count++;
                }
            }
            if(count==2){
                return true;
            }
            return false;
        };
//Consumer ->single argument but no return type return void
        Consumer<Integer> c1= (num)-> System.out.println(num);

        //supiller does not have and argurmnt   reverse of consumer
        Supplier<Integer> s1= ()->(int) Math.random();


    }
}