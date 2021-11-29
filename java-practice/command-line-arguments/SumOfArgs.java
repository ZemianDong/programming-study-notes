public class SumOfArgs{
    public static void main(String[] args) {
        int sum=0;
        for(String s:args){
            try{
                int i=Integer.parseInt(s);
                sum+=i;
            }catch(NumberFormatException e){
                continue;
            }
        }
        System.out.println(sum);
    }
}