package StringDemo;

public class ReverseString {
    public static void main(String[] args) {


        String num="abhishek";

        for(int i=0; i<num.length();i++)
        {
            System.out.println(num.charAt(i));
        }
        System.out.println();
        for(int i=num.length()-1; i>=0;i--)
        {
            System.out.print(num.charAt(i));
        }



    }
}
