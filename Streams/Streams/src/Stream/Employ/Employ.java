package Stream.Employ;

import java.util.*;
import java.util.stream.Collectors;



public class Employ {
    public  static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Amit", "Tech",50000),
                new Employee(2, "Neha", "HR",40000),
                new Employee(3, "Rahul", "Tech",60000),
                new Employee(4, "Priya", "Finance",40000),
                new Employee(5, "Vikas", "Tech",70000),
                new Employee(6, "Sneha", "Marketing",23000),
                new Employee(7, "Arjun", "Tech",125000)
        ,new Employee(8, "Riya", "Finance",60000)
        );
        employees.stream()
                .filter(x->x.getRole()=="Tech").

                forEach(s->System.out.print(s.getName()+" " ));
        System.out.println();
        System.out.println("___________________________________________________");
        employees.stream()
                .filter(x->x.getRole()=="Tech").
                map(x->x.getName()).
                forEach(s->System.out.print(s+" " ));
       List<String>s= employees.stream()
                .filter(x->x.getRole()=="Tech").
                map(x->x.getName()).
                collect(Collectors.toList());
        System.out.println( s);
        System.out.println();

        Map<String,String> emp=
                employees.stream().filter(x->x.getRole()=="Tech")
                .collect(
                Collectors.toMap(x->x.getName()
                        ,x->x.getRole()));
        System.out.println(emp);
        List<Employee> sta = employees.stream()
                .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                .limit(2)
                .collect(Collectors.toList());

        System.out.println(sta);
    List<Employee> revised_list=   employees.stream().sorted((em1,em2)->{
            if(em1.getSalary()<em2.getSalary()){
                return -1;
            }if(em1.getSalary()>em2.getSalary()){
                return 1;
            }else {
                return em1.getName().compareTo(em2.getName());
            }
        }).collect(Collectors.toList());
        System.out.println(revised_list);
        List<Integer> list1= new ArrayList<>(Arrays.asList(1, 2, 2, 4, 4, 6, 78, 8, -9, 1));

       Map<Integer, Long> map=list1.stream().
               collect(Collectors.groupingBy(x->x,Collectors.counting()));
       System.out.println(map);
       /// count te employ  from the eac department;
      Map<String,Long>   emp01=   employees.stream().
              collect(Collectors.groupingBy(x->x.getRole(),
                      Collectors.counting()));
      System.out.println(emp01);
        // average slary in each departmet
      Map<String,Double> avgdep= employees.stream().collect(Collectors.groupingBy(x->x.getRole(),
                Collectors.averagingInt(x->x.getSalary())));
        System.out.println(avgdep);
        //highest paid employ in each departemtn
       Map<String, Optional<Employee>> maxsal=  employees.stream().collect(Collectors.groupingBy(x->x.getRole()
        ,Collectors.maxBy(Comparator.comparingInt(x->x.getSalary()))));
       System.out.println(maxsal    );
       // join all te names as teh stirng
      String res=  employees.stream()
              .map(x->x.getName()).
              collect(Collectors.joining("  |"));
        System.out.println(res);

        employees.parallelStream().forEach(x-> System.out.print(x.getName()+" "));


       // total slalray very fast
        System.out.println();
       Integer sum= employees.parallelStream()
                .map(x -> x.getSalary())
                .reduce(0, (a, b) -> a + b);
        System.out.println(sum);





    }
    //highest paid employ in each departemtn







}
