
public class LeastAmount {
    public static void main(String[] args) {
        String str="Laptop 50;orange 10";
        String[] arr=str.split(";");
        int min=Integer.MAX_VALUE;
        String minpro="";
        for(String k :arr){
            String[] z=k.split(" ");
            int val=Integer.parseInt(z[1]);
            if(val<min){
                min=val;
                minpro=z[0];
            }
        }
        System.out.println(min);
        System.out.println(minpro);
    }
}
