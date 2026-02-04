


public class Palindrome{
    public Palindrome(int data){
        String temp = String.valueOf(data);
        ReverseString obj = new ReverseString();
        String temp1 = obj.reverse(temp);

        if(temp.equals(temp1)){
            System.out.println(data+"\tThe given data is Palindrome");
        }
        else{
            System.err.println(data+"\tThe given data is not Palindrome");
        }

    }
    public Palindrome(String data){
        ReverseString obj = new ReverseString();
        String temp = obj.reverse(data);
        if(data.equals(temp)){
             System.out.println(data+"\tThe given data is Palindrome");
        }
        else{
            System.err.println(data+"\tThe given data is not Palindrome");
        }
    }
}