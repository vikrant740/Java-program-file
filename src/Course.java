import javax.imageio.stream.ImageInputStream;

public class Course {
    String name;
    int Duration;

     Course() {
         System.out.println("constructor called");
    }

    public static void main(String[] args) {
        System.out.println("before object create");
        Course c=new Course();
        c.name="java full stack";
        System.out.println("After object create");
        c.learn(c);
        Course c2=new Course();
    }
    void learn( Course c)
    {
        System.out.println("we are learning" + c.name);
    }
}
