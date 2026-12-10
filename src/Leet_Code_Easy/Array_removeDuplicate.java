package Leet_Code_Easy;

public class Array_removeDuplicate {

    public static int remove(int[] arr){
        int i=0;
        int j=1;
        while(j< arr.length){
            if(arr[i]!=arr[j]){
                arr[i+1]=arr[j];
                j++;
                i++;
            }else{
            j++;}
        }


       return i+1;
    }

    public static void main(String[] args) {
        int[] arr={1,1,2,3,3,4};
        int k=remove(arr);
        for(int i=0;i<k;i++){
            System.out.println(arr[i]);
        }
    }
}
