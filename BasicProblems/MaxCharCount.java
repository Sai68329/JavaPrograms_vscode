public class MaxCharCount{
    public static void main(String[] args){
        String s="aabbbcccdddd";
        int[] count=new int[26];
        for(char ch:s.toCharArray()){
            count[ch-'a']++;
        }
        char maxchar='a';
        int maxval=count[0];
        
        for(int i=1;i<26;i++){
            if(count[i]>maxval){
                maxval=count[i];
                maxchar=(char)(i+'a');
                
            }
        }
        
        System.out.println(maxchar);
        
        
    }
} 
