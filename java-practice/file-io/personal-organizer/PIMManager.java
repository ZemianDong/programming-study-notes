import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.*;
import java.text.*;

abstract class PIMEntity{
    String Priority;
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
}

interface MyDate{
    SimpleDateFormat df=new SimpleDateFormat("MM/dd/yyyy");
    public void setDate(String s) throws ParseException;
}  

class PIMTodo extends PIMEntity implements MyDate{
    Date date;
    String text;
    public PIMTodo(){}
    public PIMTodo(String s){
        fromString(s);
    }
    public void setText(String s){
        text=s;
    }

    public void setDate(String s) throws ParseException{
        date=df.parse(s);
    }

    public void fromString(String s){
        Pattern re=Pattern.compile("TODO (?<priority>\\w+) (?<date>\\d{1,2}/\\d{1,2}/\\d{4}) (?<text>.+)");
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
        return "TODO "+Priority+" "+df.format(date)+" "+text;
    }
}


class PIMNote extends PIMEntity{
    String text;
    public PIMNote(){}
    public PIMNote(String s){
        fromString(s);
    }
    public void setText(String s){
        text=s;
    }
    public void fromString(String s){
        Pattern re=Pattern.compile("NOTE (?<priority>\\w+) (?<text>.+)");
        Matcher m=re.matcher(s);
        if(m.matches()){
            Priority=m.group("priority");
            text=m.group("text");
        }
    }
    public String toString(){
        return "NOTE "+Priority+" "+text;
    }
}

class PIMAppointment extends PIMEntity implements MyDate{
    Date date;
    String description;
    public PIMAppointment(){}
    public PIMAppointment(String s){
        fromString(s);
    }
    public void setDate(String s) throws ParseException{
            date=df.parse(s);
    }
    public void setDescription(String s){
        description=s;
    }
    
    public void fromString(String s){
        Pattern re=Pattern.compile("APPOINTMENT (?<priority>\\w+) (?<date>\\d{1,2}/\\d{1,2}/\\d{4}) (?<description>.+)");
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
        return "APPOINTMENT "+Priority+" "+df.format(date)+" "+description;
    }
}

class PIMContact extends PIMEntity{
    String first_name;
    String last_name;
    String email_address;
    public PIMContact(){}
    public PIMContact(String s){
        fromString(s);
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
        Pattern re=Pattern.compile("CONTACT (?<priority>\\w+) (?<firstname>\\w+) (?<lastname>\\w+) (?<emailaddress>[A-Za-z0-9@.]+)");
        Matcher m=re.matcher(s);
        if(m.matches()){
            Priority=m.group("priority");
            first_name=m.group("firstname");
            last_name=m.group("lastname");
            email_address=m.group("emailaddress");
        }
    }
    public String toString(){
        return "CONTACT "+Priority+" "+first_name+" "+last_name+" "+email_address;
    }
}

public class PIMManager{
    static ArrayList<PIMEntity> PIMUsers=new ArrayList<>();
    static void showList(){
        System.out.printf("There are %d items.\n",PIMUsers.size());
        for(PIMEntity item: PIMUsers){
            System.out.println(item);
        } 
    }
    static PIMEntity Create() throws ParseException{
        System.out.println("---Enter an item type(todo, note, contact or appointment)---");
        Scanner in=new Scanner(System.in);
        while(true){
            String command=in.nextLine();
            switch(command){
                case "todo"->{
                    PIMTodo newItem=new PIMTodo();
                    System.out.println("Enter date for todo item:");
                    newItem.setDate(in.nextLine());
                    System.out.println("Enter todo text:");
                    newItem.setText(in.nextLine());
                    System.out.println("Enter todo priority:");
                    newItem.setPriority(in.nextLine());
                    return newItem;
                    
                }
                case "note"->{
                    PIMNote newItem=new PIMNote();
                    System.out.println("Enter text for note:");
                    newItem.setText(in.nextLine());
                    System.out.println("Enter note priority:");
                    newItem.setPriority(in.nextLine());
                    return newItem;
                }
                case "contact"->{
                    PIMContact newItem=new PIMContact();
                    System.out.println("Enter first name of the contact:");
                    newItem.setFName(in.nextLine());
                    System.out.println("Enter last name of the contact:");
                    newItem.setLName(in.nextLine());
                    System.out.println("Enter email address:");
                    newItem.setEmail(in.nextLine());
                    System.out.println("Enter contact priority:");
                    newItem.setPriority(in.nextLine());
                    return newItem;
                }
                case "appointment"->{
                    PIMAppointment newItem=new PIMAppointment();
                    System.out.println("Enter date for appointment:");
                    newItem.setDate(in.nextLine());
                    System.out.println("Enter description of appointment:");
                    newItem.setDescription(in.nextLine());
                    System.out.println("Enter appointment priority:");
                    newItem.setPriority(in.nextLine());
                    return newItem;
                }
                default->{
                    System.out.println("Your input is wrong! The item type must be todo, note, contact or appointment.");
                }
            }
        }
    }
    static void Save(){
        Scanner in=new Scanner(System.in);
        System.out.print("Input the filename in which you want to save the list: ");
        String filename=in.nextLine();
        BufferedWriter bw=null;
        try{
            bw=new BufferedWriter(new FileWriter(filename));
            for(PIMEntity item:PIMUsers){
                bw.write(item.toString());
                bw.write("\n");
                bw.flush();
            }
            bw.close();
            System.out.println("Saved successfully.");
            
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
    
    static void Load(){
        Scanner in=new Scanner(System.in);
        System.out.print("Input the filename in which you want to load the list: ");
        String filename=in.nextLine();
        try{
            BufferedReader br=new BufferedReader(new FileReader(filename));
            String line=null;
            while((line=br.readLine())!=null){
                switch(line.split(" ")[0]){
                    case "TODO"->{
                        PIMUsers.add(new PIMTodo(line));
                    }
                    case "NOTE"->{
                        PIMUsers.add(new PIMNote(line));
                    }
                    case "CONTACT"->{
                        PIMUsers.add(new PIMContact(line));
                    }
                    case "APPOINTMENT"->{
                        PIMUsers.add(new PIMAppointment(line));
                    }
                }
            }
            br.close();
            System.out.println("Loaded successfully.");
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) throws ParseException {
        System.out.println("Welcome to PIM.");
        Scanner in=new Scanner(System.in);
        while(true){
            System.out.println("---Enter a command(supported commands are List Create Save Load and Quit)---");
            String command=in.nextLine();
            switch(command){
                case "List" -> showList();
                case "Create" ->{
                    PIMUsers.add(Create());
                }
                case "Save" ->Save();
                case "Load" ->Load();
                case "Quit"-> System.exit(0);
                default -> {
                    System.out.println("Your input is wrong! The item type must be List Create Save Load or Quit.");
                }
            }
        }
    }
}