package Questions;

public class Q3 {
    public static void main(String[] args) {
        try
        {
            int arr[]={ 12,15,14,45,25};
            System.out.println(arr[1]);
        }
        catch (ArithmeticException e)
        {
            System.out.println("ArithmethicExeception");
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("ArrayIndexOutOfBoundsException");
        }
        finally {
            System.out.println("hello finally");
        }
    }
}

