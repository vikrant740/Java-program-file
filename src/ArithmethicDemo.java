import java.io.FilterOutputStream;

public class ArithmethicDemo {
    public static void main(String[] args) {
        System.out.println("before exception");
        try{
            int a=10/0;//Arithmethicexception-->parent-->runtime-->parent-->Exception
        }
        catch (Exception r)
        {
            System.out.println(r.getMessage());
        }
        System.out.println("After handling");
    }
}
