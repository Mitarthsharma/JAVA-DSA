package Leet_Code_Easy;

public class square_of_sortedArray {

    public static void func(int[] arr){
        int left=0;
        int right=arr.length-1;
        int[] arr1=new int[arr.length];
        int pos=arr.length-1;
        while(left<=right){
            int leftSqr=arr[left]*arr[left];
            int rightSqr=arr[right]*arr[right];
            if(rightSqr>leftSqr){
                arr1[pos]=rightSqr;
                right--;
            }else{
                arr1[pos]=leftSqr;
                left++;

            }
            pos--;

        }

        for(int i=0;i<arr1.length;i++){
            System.out.println(arr1[i]);
        }
    }

    public static void main(String[] args) {
        int[] arr={-4,-1,0,3,10};
        func(arr);

    }

}
