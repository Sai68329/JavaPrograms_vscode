public class DemoStr {
    public static void main(String[] args) {
        // String str="hello";
        // String ans="";
        // for(int i=str.length()-1;i>=0;i--){
        // ans+=str.charAt(i);
        // }
        // System.out.println(ans);

        String str = "malayam";
        int l = 0, r = str.length() - 1;
        boolean isbool=false;
        if (l < r) {
            for (int i = 0; i < str.length()/2; i++) {
                if (str.charAt(l) == str.charAt(r)) {
                    isbool=true;
                    l++;
                    r--;
                }else{
                    isbool=false;
                }
            }
        }else{
            isbool=false;
        }

        if(isbool){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a palindrome");
        }
    }
}
