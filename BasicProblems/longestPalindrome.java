import java.util.*;
class longestPalindrome {
    public static void main(String[] args) {
        String k="acciojobs";
        int res=longestPalindrome(k, 0, k.length()-1);
        System.out.println(res);
    }
    public static int longestPalindrome(String s, int start, int end){
        if(start>end){
            return 0;
        }
        if(start==end){
            return 1;
        }
        if(s.charAt(start)==s.charAt(end)){
            return 2+longestPalindrome(s, start+1, end-1);
        }else{
            return Math.max(longestPalindrome(s, start+1, end), longestPalindrome(s, start, end-1));
        }
    }
}
