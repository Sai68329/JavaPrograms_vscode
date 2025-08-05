public class SpiralOfMatrix {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
       
        int[][] arr={{1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12}};
        
        int r=3;
        int c=4;
        
        int top=0, bottom=r-1;
        int left=0, right=c-1;
        
        while(top<=bottom && left<=right){
            for(int i=top;i<=right;i++){
                System.out.print(arr[top][i]+" ");
            }
            top++;
            
            for(int i=top;i<=bottom;i++){
                System.out.print(arr[i][right]+" ");
            }
            right--;
            
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.print(arr[bottom][i]+" ");
                }
                bottom--;
            }
            
            
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(arr[i][left]+" ");
                }
                left++;
            } 
            
        }
        
    }

}
