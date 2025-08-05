package StringArray;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class StrArr {
    public static void main(String[] args) {
        // Find the Maximum and Minimum in an Array
        // int[] arr = { 5, 2, 9, 1, 7 };
        // int max = arr[0], min = arr[0];
        // for (int k : arr) {
        // if (max < k) {
        // max = k;
        // } if(min>k){
        // min = k;
        // }
        // }
        // System.out.println("LargestNumber is "+max);
        // System.out.println("Smallest Number is "+min);

        // Reverse an Array
        // int[] arr={1,2,3,4,5};
        // int[] krr=new int[arr.length];
        // int j=0;
        // for(int i=arr.length-1;i>=0;i--){
        // krr[j++]=arr[i];
        // }
        // print krr
        // int n=arr.length;
        // for(int i=0;i<n/2;i++){
        // int temp=arr[i];
        // arr[i]=arr[n-1-i];
        // arr[n-i-1]=temp;
        // }
        // print arr
        // System.out.println(Arrays.toString(arr));

        // Check if an Array is Sorted
        // int[] arr={1,2,3,5,5};
        // int k=arr[0];
        // boolean isbool=false;
        // for(int i=0;i<arr.length;i++){
        // if(k==arr[i]){
        // isbool=true;
        // k++;
        // }else{
        // isbool=false;
        // break;
        // }

        // }
        // System.out.println(isbool);

        // Count Frequency of Elements
        // int[] arr={1,2,2,3,1};
        // Map<Integer, Integer> mymap=new HashMap<>();
        // for(int i:arr){
        // if(!mymap.containsKey(i)){
        // mymap.put(i, 1);
        // }else{
        // mymap.put(i, mymap.get(i)+1);
        // }
        // }
        // System.out.println(mymap);

        // Remove Duplicates from Sorted Array
        // int[] arr={1,1,2,2,3};
        // Set<Integer> set=new HashSet<>();
        // for(int i:arr){
        // set.add(i);
        // }
        // System.out.println(set);

        // int i=0;
        // for(int j=1;j<arr.length;j++){
        // if(arr[j]!=arr[i]){
        // i++;
        // arr[i]=arr[j];
        // }
        // }
        // int len=i+1;
        // int[] krr=Arrays.copyOfRange(arr, 0, len);
        // System.out.println(Arrays.toString(krr));

        // length of last word
        // String s="Hello world";
        // String[] arr=s.split(" ");
        // System.out.println(arr[arr.length-1].length());

        // check iif a string is palindrome
        // String s="madam";
        // String k="";
        // for(int i=s.length()-1;i>=0;i--){
        // k+=s.charAt(i);
        // }
        // if(k.equals(s)){
        // System.out.println("Palindrome");
        // }else{
        // System.out.println("Non-palindrome");
        // }

        // count vowels and consonants
        // String str="hello";
        // String s=str.toLowerCase();
        // HashMap<String, Integer> k=new HashMap<>();
        // int v=0;
        // int c=0;
        // for(int i=0;i<s.length();i++){
        // if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' ||
        // s.charAt(i)=='o' || s.charAt(i)=='u'){
        // k.put("vowels", ++v);
        // }else{
        // k.put("Consonants", ++c);
        // }
        // }
        // System.out.println(k);

        // Two Sum
        // int arr[] = {2,7,11,15};
        // int t = 9;
        // int l = 0, r = arr.length - 1;
        // int[] ans=new int[2];
        // if (r > l) {
        //     for (int i = 0; i < arr.length; i++) {
        //         if(arr[l]+arr[r]==t){
        //             ans[0]=l;
        //             ans[1]=r;
        //         }else if(arr[l]>arr[r]){
        //             l++;
        //         }else{
        //             r--;
        //         }
        //     }
        // }
        // System.out.println(Arrays.toString(ans));

        // Move Zeros to End
        // int[] arr={0,1,0,3,12};
        // int i=0;
        // for(int j=1;j<arr.length;j++){
        //     if(arr[j]!=0){
        //         int temp=arr[i];
        //         arr[i]=arr[j];
        //         arr[j]=temp;
        //         i++;
        //     }
        // }
        // System.out.println(Arrays.toString(arr));


        // Rotate an Array by k steps 
        // int[] arr={1,2,3,4,5,6,7};
        // int k=3;
        // int[] krr=new int[arr.length];
        // for(int i=0;i<arr.length;i++){
        //     if(i<=k){
        //         krr[i+k]=arr[i];
        //     }else{
        //         krr[i-k-1]=arr[i];
        //     }
        // }
        // System.out.println(Arrays.toString(krr));

        // first Non-repeating Character
        String s="swiss";
        int i=0;
        HashMap<Character, Integer> countmap=new HashMap<>(); 
        for(int j=1;j<s.length();j++){
            if(!countmap.containsKey(s.charAt(i))){
                
            }
        }





    }
}
