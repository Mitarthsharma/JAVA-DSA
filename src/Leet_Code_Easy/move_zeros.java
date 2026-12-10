package Leet_Code_Easy;

public class move_zeros {

    public static void func(int[] arr){
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[j]=arr[i];
                j++;
            }
        }
        for(int x=j;x< arr.length;x++){
            arr[x]=0;
        }

        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]);
        }
    }

    public static void optiFunc(int[] arr){
        int i=0;
        int j=0;
        while(j<arr.length){
            if(arr[j]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j++;
            }
            else{
                j++;
            }

        }
        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]);
        }
    }

    public static void main(String[] args) {
        int[] arr={0,1,0,2,3};
//        func(arr);
        optiFunc(arr);
    }

}
