package StringDemo;

public class Vowels {
    public static void main(String[] args) {
        String s1="Rajnishrai";
        int v=0,c=0;

        for(char c1:s1.toCharArray())
        {
            if("aeiou".indexOf(c1)!=-1)
            {
                v++;
            }
            else{
                c++;
            }
        }

        System.out.println("vowels count =" +v);
        System.out.println("constant count =" +c);
    }
}
