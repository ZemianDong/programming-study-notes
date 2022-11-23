package PIMwithGUI;


import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.util.*;
import javax.swing.*;


public class EditItem {
    GUI owner;
    
}

class EditTodo extends EditItem implements ActionListener{
    PIMTodo item;
    GUI owner;
    boolean modified=false;
    public EditTodo(GUI gui){
        this(gui,new PIMTodo());
        this.modified=false;
    }
    public EditTodo(GUI gui,PIMEntity item){
        this.item=(PIMTodo)item;
        this.owner=gui;
        this.modified=true;
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        JOptionPane pane=new JOptionPane("日期(格式mm/dd/yyyy)",
        JOptionPane.INFORMATION_MESSAGE,
        JOptionPane.OK_CANCEL_OPTION);
        
        pane.setWantsInput(true);
        pane.setLayout(new GridLayout(4,1));
        
        JPanel textPanel=new JPanel(new GridLayout(2,1));
        JPanel priorPanel=new JPanel(new FlowLayout());
        
        JLabel textLabel=new JLabel("待办事项");
        JLabel priorLabel=new JLabel("优先级：");
        
        JTextField textField=new JTextField(20);
        JComboBox priorBox=new JComboBox(new String[]{"Normal","Urgent","Immediate"});

        priorPanel.add(priorLabel);
        priorPanel.add(priorBox);
        textPanel.add(textLabel);
        textPanel.add(textField);
        
        pane.add(textPanel);
        pane.add(priorPanel);

        JDialog jDialog=pane.createDialog(owner,"添加待办事项");
        jDialog.setLocationRelativeTo(null);
        jDialog.setVisible(true);
        String date=(String) pane.getInputValue();
        String priority=(String) priorBox.getSelectedItem();
        String text=textField.getText();
        try {
            if(modified)
                owner.User.remove(item);
            owner.User.add(new PIMTodo(priority,date,text));
        } catch (ParseException e1) {
            e1.printStackTrace();
        } catch (CustomizedException e1) {
            e1.printStackTrace();
        }
    }
}
class EditNote extends EditItem implements ActionListener{
    PIMNote item;
    GUI owner;
    boolean modified=false;
    public EditNote(GUI gui){
        this(gui,new PIMNote());
        this.modified=false;
    }
    public EditNote(GUI gui,PIMEntity item){
        this.item=(PIMNote)item;
        this.owner=gui;
        this.modified=true;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
                JOptionPane pane=new JOptionPane("输入内容",
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.OK_CANCEL_OPTION);

                pane.setWantsInput(true);
                pane.setLayout(new FlowLayout());
                
                JLabel priorLabel=new JLabel("优先级：");
                JComboBox priorBox=new JComboBox(new String[]{"Normal","Urgent","Immediate"});
                //中文字符匹配有些会匹配不上，因为PIMEntity.java里的正则表达式匹配只规定了英文
                
                pane.add(priorLabel);
                pane.add(priorBox);
                JDialog jDialog=pane.createDialog(owner,"添加备忘录");
                jDialog.setLocationRelativeTo(null);
                jDialog.setVisible(true);
                String text=(String) pane.getInputValue();
                String priority=(String) priorBox.getSelectedItem();
        try {
            if(modified)
                owner.User.remove(item);
            owner.User.add(new PIMNote(priority,text));
        } catch (CustomizedException e1) {
            e1.printStackTrace();
        }
    }
}
class EditContact extends EditItem implements ActionListener{
    PIMContact item;
    GUI owner;
    boolean modified=false;
    public EditContact(GUI gui){
        this(gui,new PIMContact());
        this.modified=false;
    }
    public EditContact(GUI gui,PIMEntity item){
        this.item=(PIMContact)item;
        this.owner=gui;
        this.modified=true;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
                JOptionPane pane=new JOptionPane("电子邮箱",
                JOptionPane.INFORMATION_MESSAGE,
                JOptionPane.OK_CANCEL_OPTION);

                pane.setWantsInput(true);
                pane.setLayout(new GridLayout(6,1));
                
                
                JPanel fnPanel=new JPanel(new FlowLayout());
                JPanel lnPanel=new JPanel(new FlowLayout());
                JPanel priorPanel=new JPanel(new FlowLayout());
                
                JLabel fnLabel=new JLabel("名");
                JLabel lnLabel=new JLabel("姓");
                JLabel priorLabel=new JLabel("优先级：");
                
                JTextField fnField=new JTextField(10);
                JTextField lnField=new JTextField(10);
                JComboBox priorBox=new JComboBox(new String[]{"Normal","Urgent","Immediate"});
                
                priorPanel.add(priorLabel);
                priorPanel.add(priorBox);
                fnPanel.add(fnLabel);
                fnPanel.add(fnField);
                lnPanel.add(lnLabel);
                lnPanel.add(lnField);
                
                pane.add(fnPanel);
                pane.add(lnPanel);
                pane.add(priorPanel);

                JDialog jDialog=pane.createDialog(owner,"添加联系人");
                jDialog.setLocationRelativeTo(null);
                jDialog.setVisible(true);
                String ed=(String) pane.getInputValue();
                String priority=(String) priorBox.getSelectedItem();
                String fn=fnField.getText();
                String ln=lnField.getText();
        try {
            if(modified)
                owner.User.remove(item);
            owner.User.add(new PIMContact(priority,fn,ln,ed));
        } catch (CustomizedException e1) {
            e1.printStackTrace();
        }
    }
}
class EditAppointment extends EditItem implements ActionListener{
    PIMAppointment item;
    GUI owner;
    boolean modified=false;
    public EditAppointment(GUI gui){
        this(gui,new PIMAppointment());
        this.modified=false;
    }
    public EditAppointment(GUI gui,PIMEntity item){
        this.item=(PIMAppointment)item;
        this.owner=gui;
        this.modified=true;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
                JOptionPane pane=new JOptionPane("日期(格式mm/dd/yyyy)",
                JOptionPane.INFORMATION_MESSAGE,
                JOptionPane.OK_CANCEL_OPTION);

                pane.setWantsInput(true);
                pane.setLayout(new GridLayout(4,1));
                
                JPanel textPanel=new JPanel(new GridLayout(2,1));
                JPanel priorPanel=new JPanel(new FlowLayout());
                
                JLabel textLabel=new JLabel("约会描述");
                JLabel priorLabel=new JLabel("优先级：");
                
                JTextField textField=new JTextField(20);
                JComboBox priorBox=new JComboBox(new String[]{"Normal","Urgent","Immediate"});

                priorPanel.add(priorLabel);
                priorPanel.add(priorBox);
                textPanel.add(textLabel);
                textPanel.add(textField);
                
                pane.add(textPanel);
                pane.add(priorPanel);

                JDialog jDialog=pane.createDialog(owner,"添加约会");
                jDialog.setLocationRelativeTo(null);
                jDialog.setVisible(true);
                String date=(String) pane.getInputValue();
                String priority=(String) priorBox.getSelectedItem();
                String desc=textField.getText();
        try {
            if(modified)
                owner.User.remove(item);
            owner.User.add(new PIMAppointment(priority,date,desc));
        } catch (CustomizedException e1) {
            e1.printStackTrace();
        } catch (ParseException e1) {
            e1.printStackTrace();
        }
    }
}
