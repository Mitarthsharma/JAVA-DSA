package Leet_Code_Easy;

public class odd_inArray {
    public static void oddNum(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            int num=arr[i]%2;
            if(num==1){
                sum+=arr[i];
            }


        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        oddNum(arr);
    }
}
