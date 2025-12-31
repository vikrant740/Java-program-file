package throwsDemo;

public class ThrowThrows {
    public static void main(String[] args) {
        try {
            checkAgeCalculator(15);
        }
        catch (Exception e)
        {
            System.out.println("check failed: "+e.getMessage());
        }
    }
    public static void checkAgeCalculator(int age) throws Exception
    {
        if (age<0)
        {
            throw new Exception("Age cannot be negative");
        }
        if (age<18)
        {
            throw new Exception("You are under 18");
        }
    }
}
