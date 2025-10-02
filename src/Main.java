import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Employee> setEmployee = new LinkedHashSet<>();
        setEmployee.add(new Employee("E01", "nguyen van a",25));
        setEmployee.add(new Employee("E01", "tran van b",30));
        setEmployee.add(new Employee("E02", "le thi c",20));

        for(Employee e : setEmployee){
            System.out.println(e);
        }
    }
}