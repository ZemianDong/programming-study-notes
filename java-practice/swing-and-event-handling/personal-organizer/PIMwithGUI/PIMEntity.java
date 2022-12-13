package PIMwithGUI;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.Serializable;
import java.text.*;

public abstract class PIMEntity implements Serializable{
    String Priority;
    String user_name;
    String item_type;
    PIMEntity(){
        Priority="normal";
    }
    PIMEntity(String s){
        fromString(s);
    }
    public String getPriority(){
        return Priority;
    }
    public void setPriority(String p){
        Priority=p;
    }
    abstract public void fromString(String s);
    abstract public String toString();

    static public PIMEntity create(String s){
        switch(s.split(" ")[0]){
            case "TODO"->{
                return new PIMTodo(s);
            }
            case "NOTE"->{
                return new PIMNote(s);
            }
            case "CONTACT"->{
                return new PIMContact(s);
            }
            case "APPOINTMENT"->{
                return new PIMAppointment(s);
            }
            default->{
                return null;
            }
        }
    }

}

interface MyDate{
    SimpleDateFormat df=new SimpleDateFormat("MM/dd/yyyy");
    public void setDate(String s) throws ParseException;
}  

class PIMTodo extends PIMEntity implements MyDate{
    Date date;
    String text;
    String item_type="TODO";

    public PIMTodo(){super.item_type=this.item_type;}
    public PIMTodo(String s){
        fromString(s);
    }
    public PIMTodo(String priority,String date,String text) throws ParseException{
        this();
        Priority=priority;
        this.text=text;
        this.date=df.parse(date);
    }
    public void setText(String s){
        text=s;
    }

    public void setDate(String s) throws ParseException{
        date=df.parse(s);
    }

    public void fromString(String s){
        super.item_type=this.item_type;
        Pattern re=Pattern.compile(item_type+" (?<priority>\\w+) (?<date>\\d{1,2}/\\d{1,2}/\\d{4}) (?<text>.+)");
        Matcher m=re.matcher(s);
        if(m.matches()){
            Priority=m.group("priority");
            try{
                date=df.parse(m.group("date"));
            }catch(ParseException e){
                System.out.println("The date is wrong. Please re-enter the date of this item.");
            }
            text=m.group("text");
        }
    }
    public String toString(){
        return item_type+" "+Priority+" "+df.format(date)+" "+text;
    }
}


class PIMNote extends PIMEntity{
    String text;
    String item_type="NOTE";
    public PIMNote(){super.item_type=this.item_type;}
    public PIMNote(String s){
        fromString(s);
    }
    public PIMNote(String priority,String text){
        this();
        Priority=priority;
        this.text=text;
    }
    public void setText(String s){
        text=s;
    }
    public void fromString(String s){
        super.item_type=this.item_type;
        Pattern re=Pattern.compile(item_type+" (?<priority>\\w+) (?<text>.+)");
        Matcher m=re.matcher(s);
        if(m.matches()){
            Priority=m.group("priority");
            text=m.group("text");
        }
    }
    public String toString(){
        return item_type+" "+Priority+" "+text;
    }
}

class PIMAppointment extends PIMEntity implements MyDate{
    Date date;
    String description;
    String item_type="APPOINTMENT";

    public PIMAppointment(){super.item_type=this.item_type;}
    public PIMAppointment(String s){
        fromString(s);
    }
    
    public PIMAppointment(String priority,String date,String description) throws ParseException{
        this();
        Priority=priority;
        this.description=description;
        this.date=df.parse(date);
    }
    public void setDate(String s) throws ParseException{
            date=df.parse(s);
    }
    public void setDescription(String s){
        description=s;
    }
    
    public void fromString(String s){
        super.item_type=this.item_type;
        Pattern re=Pattern.compile(item_type+" (?<priority>\\w+) (?<date>\\d{1,2}/\\d{1,2}/\\d{4}) (?<description>.+)");
        Matcher m=re.matcher(s);
        if(m.matches()){
            Priority=m.group("priority");
            try{
                date=df.parse(m.group("date"));
            }catch(ParseException e){
                System.out.println("The date is wrong. Please re-enter the date of this item.");
            }
            description=m.group("description");
        }
    }
    public String toString(){
        return item_type+" "+Priority+" "+df.format(date)+" "+description;
    }
}

class PIMContact extends PIMEntity{
    String first_name;
    String last_name;
    String email_address;
    String item_type="CONTACT";

    public PIMContact(){super.item_type=this.item_type;}
    public PIMContact(String s){
        fromString(s);
    }
    public PIMContact(String priority,String first_name,String last_name,String email_address){
        this();
        Priority=priority;
        this.first_name=first_name;
        this.last_name=last_name;
        this.email_address=email_address;
    }
    public void setFName(String s){
        first_name=s;
    }
    public void setLName(String s){
        last_name=s;
    }
    public void setEmail(String s){
        email_address=s;
    }
    public void fromString(String s){
        super.item_type=this.item_type;
        Pattern re=Pattern.compile(item_type+" (?<priority>\\w+) (?<firstname>\\w+) (?<lastname>\\w+) (?<emailaddress>[A-Za-z0-9@.]+)");
        Matcher m=re.matcher(s);
        if(m.matches()){
            Priority=m.group("priority");
            first_name=m.group("firstname");
            last_name=m.group("lastname");
            email_address=m.group("emailaddress");
        }
    }
    public String toString(){
        return item_type+" "+Priority+" "+first_name+" "+last_name+" "+email_address;
    }
}