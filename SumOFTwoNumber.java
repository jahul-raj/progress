
public class SumOFTwoNumber{
    public SumOFTwoNumber(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]+arr[i+1]==target){
                int j=i+1;
                System.out.println("the given target nuber "+target+" "+" index is :"+" "+i+" "+j);
                break;
            }
            }
        }
}