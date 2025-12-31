package throwsDemo;

public class ThrowDemo {
    public static void main(String[] args) {
        try {

            withdraw(1000, 2000);
        }
        catch (Exception e)
        {
            System.out.println("Error"+e.getMessage());
        }
    }
    public static void withdraw(double bal,double amt) throws Exception
    {
        if (amt>bal)
        {

            // System.out.println("insufficent balance");
                throw new Exception("insufficent balance");

        }
        System.out.println("withdrawl sucessful");
    }
}
