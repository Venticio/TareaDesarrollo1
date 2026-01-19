package I.fixed;

public class Demo {

    public static void main(String[] args) {

        HumanWorker human = new Employee();
        RobotWorker robot = new Robot();    
        human.work();
        human.eat();    
        human.sleep();
        robot.work();

    }

}
