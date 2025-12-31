public class ChildParent {
    public static void main(String[] args) {
        String s=null;
        try
        {
            int length =s.length();
        }
        catch (NullPointerException e){
            System.out.println("NullPointerException");
        }
        catch (Exception e)
        {
            System.out.println("Exception..");
        }
    }
}
