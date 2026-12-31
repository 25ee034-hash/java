import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> employee = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salaries of 5 employees:");
        for(int i=0;i<5;i++){
            int salary = sc.nextInt();
            employee.add(salary);
        }
        System.out.println("Salaries of 5 employees are: "+employee);
        System.out.println("no.of salaries are: "+employee.size());
        System.out.println("25000 salary exists: "+employee.contains(25000));
        employee.set(4,7000);
        System.out.println("Final Salaries: "+employee);
    }
}
