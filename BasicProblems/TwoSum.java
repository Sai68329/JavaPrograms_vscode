public class TwoSum {
    public static void main(String[] args){
        int[] arr={1,2,3,4,6};
        int tar=6;
        int l=0, r=arr.length-1;
        int a=0, b=0;
        while(l<r){
            if(arr[l]+arr[r]==tar){
                a=arr[l];
                b=arr[r];
            }else if(arr[l]+arr[r]<tar){
                l++;
            }else{
                r--;
            }
        }
        System.out.println(a+" "+b);
    }
}
