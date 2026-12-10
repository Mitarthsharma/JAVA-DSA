package Leet_Code_Easy;

public class TwoSum_167 {

    public static void twoSum(int[] arr,int target)
    {
        int left=0;
        int right=arr.length-1;
       while(left<right){
           int sum=arr[left]+arr[right];
           if(sum==target){

               System.out.println(arr[left]+" "+arr[right]);
               return;
           }
           if(sum>target){
               right--;
           }
           else{
               left++;
           }
       }

    }

    public static void main(String[] args) {
        int[] arr={2,7,9,11,13};
        twoSum(arr,9);

    }
}
