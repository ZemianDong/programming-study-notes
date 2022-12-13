import java.util.*;

public class Cal{
    static Calendar cal=Calendar.getInstance();
    public Cal(int month,int day,int year){
        cal.set(year, month-1, day);
        //打印这天是星期几
    }

    public void show_day_of_week(){
        System.out.println(String.format(Locale.US, "%tA",cal.getTime()));

    }
    public Cal(int month,int year){
        cal.set(Calendar.YEAR,year);
        cal.set(Calendar.MONTH, month-1);
    }

    static int get_1st_day(int month,int year){
        //这个月份第一天是星期几
        //0代表星期日，1~6代表星期一到星期六
        Calendar firstday =Calendar.getInstance();
        firstday.set(year, month, 1);
        return firstday.get(Calendar.DAY_OF_WEEK)-1;
    }

    static int get_days_total(int month,int year){
        //这个月共有几天
        Calendar firstday =Calendar.getInstance();
        firstday.set(year, month+1, 1);
        firstday.add(Calendar.DATE, -1);
        return firstday.get(Calendar.DATE);
    }

    void show(){
        //打印这个月份的日历
        int year=cal.get(Calendar.YEAR);
        int month=cal.get(Calendar.MONTH);
        int TOTAL_DAYS=get_days_total(month,year);
        int FIRST_DAY=get_1st_day(month, year);
        System.out.println(String.format(Locale.US, "%tB",cal.getTime())+" "+year);
        System.out.println("Su Mo Tu We Th Fr Sa");
        for(int i=0;i<FIRST_DAY;i++)System.out.print("   ");
        for(int i=1;i<=TOTAL_DAYS;i++){
            System.out.printf("%2d ", i);
            if((FIRST_DAY+i)%7==0)System.out.println();
        }
    
    }

    public static void main(String[] args) {
        if(args.length==3){
            //参数为月、日、年
            Cal x= new Cal(
            Integer.parseInt(args[0]), 
            Integer.parseInt(args[1]), 
            Integer.parseInt(args[2]));
            x.show_day_of_week();
        }
        else if(args.length==2){
            //参数为月、年
            Cal x= new Cal(
            Integer.parseInt(args[0]), 
            Integer.parseInt(args[1]));
            x.show();
        }
    }
}