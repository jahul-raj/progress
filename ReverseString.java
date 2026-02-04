
public class ReverseString{
    public String reverse(String str){
        char[] charArray = str.toCharArray();//string to char array
        char[] temp = new char[str.length()];
        int k=0;
        for(int i=charArray.length-1;i>=0;i--){
            temp[k]=charArray[i];
            k++;  
        }
        str = String.copyValueOf(temp);//char array to string 
        return str;
    }
}