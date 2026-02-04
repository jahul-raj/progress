import java.util.*;

public class RemoveDuplicate2 {
    int run(int[] nums){
int n = nums.length;
int j=0;
    

        Stack<Integer> stk  = new Stack<>();

        stk.push(nums[0]);

        for(int i=1;i<n;i++){
            if(nums[i]==stk.peek()){
                stk.push(nums[i]);
            }
            else{
                while(stk.peek()!=null){
                    nums[j++]=stk.pop();
                }
            }
        }
        System.out.println(nums[0]);
        return 0;
    }
    public static void main(String[] args) {
        int[] arr = {0,1,1,1,2,2,2,3,3,3,4};
        RemoveDuplicate2 obj = new RemoveDuplicate2();
        int r = obj.run(arr);
        System.out.println(r);
        for(int i:arr)
            System.out.print(i);
        
    
    }
}
