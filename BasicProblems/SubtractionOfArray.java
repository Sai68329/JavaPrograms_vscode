class SubtractionOfArray{
    public static void main(String[] args){
        int[] a={1,2,3,4};
        int[] b={2,1};
        int br=0;
        int i=a.length-1;
        int j=b.length-1;
        int k=i;
        int[] res=new int[a.length];
        while(j>=0){
            int diff=a[i]-b[j]-br;
            if(diff<0){
                br=1;
                diff+=10;
            }else{
                br=0;
            }
            res[k]=diff;
            i--;
            j--;
            k--;
        }
        
        while(i>=0){
            int diff=a[i]-br;
            if(diff<0){
                br=1;
                diff+=10;
            }else{
                br=0;
            }
            res[k]=diff;
            i--;
            k--;
        }
        
        for(int x:res){
            System.out.println(x);
        }
    }
}