package Leet_Code_Easy;

public class merge_sortedArrays {

    public static void func(int[] arr1,int[] arr2){
        int space=3;
        int right= arr1.length-1;
        int elem=arr2.length-1;
        while(elem>=0){
            if(arr1[space]>arr2[elem]){
                arr1[right]=arr2[elem];
                right--;
                elem--;
            }
            else{

                space--;
            }

        }
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]);
        }

    }

    public static void main(String[] args) {
        int[] nums1={1,3,5,0, 0, 0};
        int[] nums2={2,4,6};
        func(nums1,nums2);
    }
}
