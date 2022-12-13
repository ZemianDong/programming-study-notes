import java.util.*;

class MyNaturalNumbers{
    String integer="0";
    String decimal="0";
    int length=0;
    boolean flag=true;
    public MyNaturalNumbers(){}
    public MyNaturalNumbers(String s){
        if(s.startsWith("-")){
            flag=false;
            number_copy(s.substring(1));
        }
        else{
            flag=true;
            if(s.startsWith("+")){
                number_copy(s.substring(1));
            }
            else number_copy(s);
        }
        length=decimal.length()+integer.length();
    }
    
    public void normalization(){
        int index=0;
        while(index<this.integer.length()){
            if(this.integer.charAt(index)!='0')break;
            index++;
        }
        if(index==this.integer.length()){
            this.integer="0";
        }
        else{
            this.integer=this.integer.substring(index);
        }
        index=this.decimal.length()-1;
        while(index>=0){
            if(this.decimal.charAt(index)!='0')break;
            index--;
        }
        if(index<0){
            this.decimal="0";
        }
        else{
            this.decimal=this.decimal.substring(0,index+1);
        }
    }

    public void number_copy(String num){
        num=num.replace(",", "");
        if(num.contains(".")){
            String[] temp=num.split("\\.");
            if(temp[0].length()!=0)integer=temp[0];
            if(temp.length>1)decimal=temp[1];
        }
        else integer=num;
    }
    @Override
    public String toString(){
        if(flag)
            return "+"+integer+"."+decimal;
        else
            return "-"+integer+"."+decimal;
    }
    
    public int __unsigned_equal(MyNaturalNumbers num2){
        if(integer.length()>num2.integer.length()){
            return 1;
        }
        else if(integer.length()<=num2.integer.length()){
            return -1;
        }
        else{
            if(decimal.compareTo(num2.decimal)>0)return 1;
            else if(decimal.compareTo(num2.decimal)<0)return -1;
            else return 0;
        }
    }
    public int equals(MyNaturalNumbers num2){
        if(this.flag!=num2.flag){
            if(this.flag)return 1;
            else return -1;
        }
        else{
            if(num2.flag) return __unsigned_equal(num2);
            else return ~__unsigned_equal(num2);
        }
    }

    public void add(MyNaturalNumbers num2){
        if(this.flag^num2.flag){
            if(this.__unsigned_equal(num2)>=0){
                unsigned_sub(this, num2);
            }
            else if(this.__unsigned_equal(num2)==-1){
                unsigned_sub(num2, this);
                this.flag=!this.flag;
            }
        }
        else{
            unsigned_add(num2);
        }
    }

    public void unsigned_add(MyNaturalNumbers num2){
        int carry_flag=__decimal_unsigned_add(num2);
        __integer_unsigned_add(num2,carry_flag);
        normalization();
    }
    public int[] bit_add(char c1, char c2, int c){
        int a=c1-'0';
        int b=c2-'0';
        int[] result={0,0};
        result[0]=a+b+c>=10?a+b+c-10:a+b+c;
        result[1]=a+b+c>=10?1:0;
        return result;
    }
    public void __integer_unsigned_add(MyNaturalNumbers num2,int c_from_decimal){
        int i=this.integer.length()-1;
        int j=num2.integer.length()-1;
        int index=Math.abs(i-j);
        String s=i>j?this.integer.substring(0,index):num2.integer.substring(0,index);
        String temp="";
        int[] sum_and_c={0,c_from_decimal};
        while(i>=0&&j>=0){
            sum_and_c=bit_add(this.integer.charAt(i), num2.integer.charAt(j), sum_and_c[1]);
            temp=Integer.toString(sum_and_c[0])+temp;
            i--;j--;
        }
        while(sum_and_c[1]!=0){
            if(index>0){
                index--;
                sum_and_c=bit_add(s.charAt(index), '0', sum_and_c[1]);
                s=s.substring(0,index)+Integer.toString(sum_and_c[0])+s.substring(index+1);
            }
            else{
                s="1"+s;
                break;
            }
        }
        this.integer=s+temp;
    }
    public int __decimal_unsigned_add(MyNaturalNumbers num2){
        int i=this.decimal.length();
        int j=num2.decimal.length();
        int index=i>j?j-1:i-1;
        String s=i>j?this.decimal.substring(j):num2.decimal.substring(i);
        int[] sum_and_c={0,0};
        while(index>=0){
            sum_and_c=bit_add(this.decimal.charAt(index), num2.decimal.charAt(index), sum_and_c[1]);
            s=Integer.toString(sum_and_c[0])+s;
            index--;
        }
        this.decimal=s;
        return sum_and_c[1];
    }

    public void sub(MyNaturalNumbers num2){
        if(this.flag^num2.flag){
            unsigned_add(num2);
        }
        else{
            if(this.__unsigned_equal(num2)>=0){
                unsigned_sub(this, num2);
            }
            else if(this.__unsigned_equal(num2)==-1){
                unsigned_sub(num2, this);
                this.flag=!this.flag;
            }
        }
    }

    public void unsigned_sub(MyNaturalNumbers num1,MyNaturalNumbers num2){//先判断大小，再让大减小，求出差的绝对值
        int carry_flag=__decimal_unsigned_sub(num1,num2);
        __integer_unsigned_sub(num1,num2,carry_flag);
        normalization();
    }
    public int[] bit_sub(char c1, char c2, int c){
        int a=c1-'0';
        int b=c2-'0';
        int[] result={0,0};
        result[0]=a-b-c<0?a-b-c+10:a-b-c;
        result[1]=a-b-c<0?1:0;
        return result;
    }
    public void __integer_unsigned_sub(MyNaturalNumbers num1,MyNaturalNumbers num2,int c_from_decimal){//num1>num2
        int i=num1.integer.length()-1;
        int j=num2.integer.length()-1;
        String s=num1.integer.substring(0,i-j);
        String temp="";
        int[] diff_and_c={0,c_from_decimal};
        while(j>=0){
            diff_and_c=bit_sub(num1.integer.charAt(i), num2.integer.charAt(j), diff_and_c[1]);
            temp=Integer.toString(diff_and_c[0])+temp;
            i--;j--;
        }
        while(diff_and_c[1]!=0){
            diff_and_c=bit_sub(s.charAt(i), '0', diff_and_c[1]);
            s=s.substring(0,i)+Integer.toString(diff_and_c[0])+s.substring(i+1);
            i--;
        }
        this.integer=s+temp;
    }
    
    public int __decimal_unsigned_sub(MyNaturalNumbers num1,MyNaturalNumbers num2){//num1-num2
        int i=num1.decimal.length();
        int j=num2.decimal.length();
        int[] diff_and_c={0,0};
        String s="";
        if(i>j){
            s=num1.decimal.substring(j);
        }
        else{
            for(int iter=i;iter<j;iter++){
                num1.decimal+="0";
            }
        }
        while(j>0){
            j--;
            diff_and_c=bit_sub(num1.decimal.charAt(j), num2.decimal.charAt(j), diff_and_c[1]);
            s=Integer.toString(diff_and_c[0])+s;
        }
        this.decimal=s;
        return diff_and_c[1];
    }
}

class MyInteger extends MyNaturalNumbers{
    String integer="0";
    boolean flag=true;

    public MyInteger(String s){
        super(s);
        this.flag=super.flag;
        this.integer=super.integer;
    }
    @Override
    public String toString() {
        if(this.flag)
            return "+"+this.integer;
        else
            return "-"+this.integer;
    }
    public void add(MyInteger num2){
        super.add(num2);
        this.flag=super.flag;
        this.integer=super.integer;
    }
    public void sub(MyInteger num2){
        super.add(num2);
        this.flag=super.flag;
        this.integer=super.integer;
    }
}

public class Test1 {
    public static void main(String[] args) {
        Scanner ins=new Scanner(System.in);
        System.out.println("Input your data A and data B: ");
        String[] str=ins.nextLine().split(" ");
        MyNaturalNumbers s1=new MyNaturalNumbers(str[0]);
        MyNaturalNumbers s2= new MyNaturalNumbers(str[1]);
        System.out.println("Input your operation(add or sub): ");
        String op=ins.nextLine();
        if(op.equals("add")){
            s1.add(s2);
        }
        else if(op.equals("sub")){
            s1.sub(s2);
        }
        System.out.println(s1.toString());
    }
}