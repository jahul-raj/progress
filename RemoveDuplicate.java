

public class RemoveDuplicate 
{ 
    int remove(int[] arr){
        int j=1;
        int i=0;
        while(j<arr.length){
            if(arr[i]==arr[j])
                j++;
            else{
                i++;
                arr[i]=arr[j];
                j++;
            }
            
        }
        return i+1;
    }    
    public static void main(String[] args) {
        int[] arr = {0,0,1,1,1,2,2,3,3,4};
        RemoveDuplicate obj = new RemoveDuplicate();
        int r = obj.remove(arr);
        System.out.println(r);
        for(int i:arr)
            System.out.print(i);
    }
}