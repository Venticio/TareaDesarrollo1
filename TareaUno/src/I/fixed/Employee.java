package I.fixed;

public class Employee implements HumanWorker {

    @Override
    public void work() {
        System.err.println("Employee is working");
        
    }

    @Override
    public void eat() {
        System.out.println("Employee is eating");
        
    }

    @Override
    public void sleep() {
        System.err.println("Employee is sleeping");
        
    }

}
