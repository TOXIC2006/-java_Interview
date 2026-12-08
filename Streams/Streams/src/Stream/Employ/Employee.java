package Stream.Employ;

public class Employee {
    Integer id;
    String name;
    String Role;
    Integer salary;

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public Employee(Integer id, String name, String role, Integer salary) {
        this.id = id;
        this.name = name;
        Role = role;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Role='" + Role + '\'' +
                ", salary=" + salary +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    public Employee(Integer id, String name, String role) {
        this.id = id;
        this.name = name;
        Role = role;
    }
}
