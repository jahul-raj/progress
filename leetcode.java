
public class  leetcode{
    int l=0;
    int r=0;
    int[] sum(int[] arr,int target){
        r=arr.length-1;
        while(l!=r){
            
        if(arr[l]+arr[r]==target){
            
            return new int[]{l,r};
        }
        else if(arr[l]+arr[r]<target){
            l++;
        }
        else{
            r--;
        }
    }
        
        return null;
    }
    

    public static void main(String[] args) {
        leetcode obj = new leetcode();
        int[] arr = {2,3,4,5};
        int target = 15;
        int[] result = obj.sum(arr, target);
        if(result!=null)
            for(int j :result){
        System.out.print(j);
        }
        else
            System.out.println("not sum");

    }
}