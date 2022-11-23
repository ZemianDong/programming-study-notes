package PIMwithGUI;

import java.io.*;
import java.util.*;



public class PIMCollection{
    HashSet<PIMEntity> Items=new HashSet<>();
    String name;
    public PIMCollection(String name){
        this.name=name;
    }
    
    public boolean add(PIMEntity item) throws CustomizedException{
        return Items.add(item);
    }

    public boolean remove(PIMEntity item) throws CustomizedException{
        return Items.remove(item);
    }


    public PIMCollection getTodos() throws CustomizedException{
        PIMCollection Todos=new PIMCollection(name);
        for(PIMEntity item:this.Items){
            if(item.item_type=="TODO"){
                Todos.add(item);
            }
        }
        return Todos;
    }

    public PIMCollection getNotes() throws CustomizedException{
        PIMCollection Notes=new PIMCollection(name);
        for(PIMEntity item:this.Items){
            if(item.item_type=="NOTE"){
                Notes.add(item);
            }
        }
        return Notes;
    }

    public PIMCollection getContacts() throws CustomizedException{
        PIMCollection Contacts=new PIMCollection(name);
        for(PIMEntity item:this.Items){
            if(item.item_type=="CONTACT"){
                Contacts.add(item);
            }
        }
        return Contacts;
    }

    public PIMCollection getAppointments() throws CustomizedException{
        PIMCollection Appointments=new PIMCollection(name);
        for(PIMEntity item:this.Items){
            if(item.item_type=="APPOINTMENT"){
                Appointments.add(item);
            }
        }
        return Appointments;
    }

    void Save(String path){
        path_create(path);

        BufferedWriter bw=null;
        try{
            bw=new BufferedWriter(new FileWriter(path));
            for(PIMEntity item:Items){
                bw.write(item.toString());
                bw.write("\n");
                bw.flush();
            }
            bw.close();
            System.out.println("Saved successfully.");
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    void path_create(String path){
        File file=new File(path);
        if(!file.exists()){
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    void Load(String path) throws CustomizedException{
        path_create(path);
        try{
            BufferedReader br=new BufferedReader(new FileReader(path));
            String line=null;
            while((line=br.readLine())!=null){
                add(PIMEntity.create(line));
            }
            br.close();
            System.out.println("Loaded successfully.");
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

}
