package PIMwithGUI;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MyCalendar {
    Calendar cal=Calendar.getInstance();
    GUI owner;
    public MyCalendar(int year,int month,GUI owner){
        cal.set(year,month-1);
        this.owner=owner;
    }
    public MyCalendar(Date date,GUI owner){
        cal.setTime(date);
        this.owner=owner;
    }
    int getYear(){
        return Integer.parseInt(new SimpleDateFormat("yyyy").format(cal.getTime()));
    }
    int getMonth(){
        return Integer.parseInt(new SimpleDateFormat("MM").format(cal.getTime()));
    }
    void toNextMonth(){
        cal.set(Calendar.MONTH,getMonth());
    }
    void toLastMonth(){
        cal.set(Calendar.MONTH,getMonth()-2);

    }
    static int get_1st_day(int year,int month){
        Calendar firstday =Calendar.getInstance();
        firstday.set(year, month, 1);
        return firstday.get(Calendar.DAY_OF_WEEK)-1;
    }

    static int get_days_total(int year,int month){
        //这个月共有几天
        Calendar firstday =Calendar.getInstance();
        firstday.set(year, month+1, 1);
        firstday.add(Calendar.DATE, -1);
        return firstday.get(Calendar.DATE);
    }
    
    void draw(JPanel xPanel,JLabel y,int year,int month) throws CustomizedException{
            PIMCollection temp1=new PIMCollection("");
            PIMCollection temp2=new PIMCollection("");
            for(PIMEntity item:owner.User.getTodos().Items){
                Date tempDate=((PIMTodo)item).date;
                if(getYear()==Integer.parseInt(new SimpleDateFormat("yyyy").format(tempDate))&
                getMonth()==Integer.parseInt(new SimpleDateFormat("MM").format(tempDate))){
                    temp1.add(item);
                }
            }
            for(PIMEntity item:owner.User.getAppointments().Items){
                Date tempDate=((PIMAppointment)item).date;
                if(getYear()==Integer.parseInt(new SimpleDateFormat("yyyy").format(tempDate))&
                getMonth()==Integer.parseInt(new SimpleDateFormat("MM").format(tempDate))){
                    temp2.add(item);
                }
            }
            xPanel.removeAll();
            String[] Week={"日","一","二","三","四","五","六"};
            for(String day:Week){
                xPanel.add(new JLabel(day));
            }
            int TOTAL_DAYS=MyCalendar.get_days_total(year,month);
            int FIRST_DAY=MyCalendar.get_1st_day(year, month);
            for(int i=0;i<FIRST_DAY;i++){
                xPanel.add(new JLabel());
            }
            for(int i=1;i<=TOTAL_DAYS;i++){
                JLabel jLabel=new JLabel(""+i);
                
                for(PIMEntity item:temp1.Items){
                    Date tempDate=((PIMTodo)item).date;
                    if(i==Integer.parseInt(new SimpleDateFormat("dd").format(tempDate)))
                        jLabel.setForeground(Color.RED);
                }
                for(PIMEntity item:temp2.Items){
                    Date tempDate=((PIMAppointment)item).date;
                    if(i==Integer.parseInt(new SimpleDateFormat("dd").format(tempDate)))
                    {
                        jLabel.setOpaque(true);
                        jLabel.setBackground(Color.PINK);
                    }    
                }
                    xPanel.add(jLabel);
            }
            
            xPanel.updateUI();
            y.setText(new SimpleDateFormat("yyyy-MM").format(cal.getTime()));
    }
}
