package Questions;

public class Q4 {
    public static void main(String[] args) {
        try
        {
            try
            {
                int a=10/0;
            }
            catch (NullPointerException e)
            {
                System.out.println("inner catch");
            }
            catch (ArithmeticException e)
            {
                System.out.println("ArithmeticException");
            }
        }
        catch (Exception e)
        {
            System.out.println("outer execption");
        }
        System.out.println("done");
    }
}
