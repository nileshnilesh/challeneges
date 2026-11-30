package DSA_Questions;

import java.util.Arrays;

public class merge_sort {
    public static void main(String[] args){
        int[] arr = {5,4,3,2,1};
        arr= Merge(arr);
        System.out.println(Arrays.toString(arr)) ;

    }
    public static int[] Merge(int[] arr){
        if(arr.length == 1){
            return arr;
        }
        int mid = arr.length / 2;

        int[] left = Merge((Arrays.copyOfRange(arr,0,mid)));
        int[] right  = Merge((Arrays.copyOfRange(arr,mid,arr.length)));

        return mergeSort(left,right);
    }
    public static int[] mergeSort(int[] first,int[] second){
        int[] mix= new int[first.length+second.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i<first.length && j<second.length){
            if(first[i] < second[j]){
                mix[k] = first[i];
                i++;
            }else{
                mix[k] = second[j];
                j++;
            }
            k++;
        }
        while(i<first.length){
            mix[k] = first[i];
            i++;
            k++;
        }
        while(j<second.length){
            mix[k] = second[j];
            j++;
            k   ++;
        }
        return mix;
    }
}
