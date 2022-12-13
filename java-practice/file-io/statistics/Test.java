import java.util.*;
import java.io.*;
import java.text.*;

class Statics{
    static int static_eng_char(String filename){
        int count=0;
        try{
            BufferedReader br=new BufferedReader(new FileReader(filename));
            StringBuilder sb=new StringBuilder();
            String str=null;
            while((str=br.readLine())!=null){
                sb.append(str+"\n");
            }
            str=sb.toString();
            for(int i=0;i<str.length();i++){
                if(Character.isLetter(str.charAt(i))){
                    count++;
                }
            }
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }catch(IOException e){
            e.printStackTrace();
        }finally{
            return count;
        }
    }
    static int static_eng_str(String filename){
        int count=0;
        try{
            BufferedReader br=new BufferedReader(new FileReader(filename));
            StringBuilder sb=new StringBuilder();
            String str=null;
            while((str=br.readLine())!=null){
                sb.append(str+"\n");
            }
            str=sb.toString();
            for(String s:sb.toString().split("[^a-zA-Z\'-]")){
                if(s.matches("\\b([a-zA-Z\'-]+)\\b")){
                    count++;
                }
            }
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }catch(IOException e){
            e.printStackTrace();
        }finally{
            return count;
        }
    }
}

public class Test {
    public static void main(String[] args) {
        System.out.println("1 to count the number of English characters and the number of English Strings.");
        System.out.println("2 to output to a file.");
        System.out.println("3 to output to screen.");
        System.out.println("0 to exit.");
        Scanner in=new Scanner(System.in);
        String filename=null;
        while(true){
            System.out.println("Enter a command:");
            String cmd=in.nextLine();
            switch(cmd){
                case "1" ->{
                    System.out.print("Input the name of which file you want to count: ");
                    filename=in.nextLine();
                }
                case "2" ->{
                    System.out.print("Input the name of which file you want to output to: ");
                    try{
                        BufferedWriter bw=new BufferedWriter(new FileWriter(in.nextLine()));
                        bw.write("The number of English characters is "+Statics.static_eng_char(filename));
                        bw.newLine();
                        bw.write("The number of English strings is "+Statics.static_eng_str(filename));
                        bw.flush();
                        bw.close();
                        System.out.println("Outputted successfully.");
                    }catch(IOException e){
                        e.printStackTrace();
                    }
                }
                case "3" ->{
                    System.out.println("The number of English characters is "+Statics.static_eng_char(filename));
                    System.out.println("The number of English strings is "+Statics.static_eng_str(filename));

                }
                case "0" ->System.exit(0);
                default ->{
                    System.out.println("Your input is wrong. Please re-enter the command.");
                }
            }
        }
    }    
}

