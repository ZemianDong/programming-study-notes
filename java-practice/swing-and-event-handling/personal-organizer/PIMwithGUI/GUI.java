package PIMwithGUI;

import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.util.*;
import javax.swing.*;


public class GUI extends JFrame {

    PIMCollection User=new PIMCollection("");
    MyCalendar guiCal=new MyCalendar(new Date(),GUI.this);

    class Show_Month implements ActionListener{
        int trans=0;
        JPanel xPanel;
        JLabel jLabel;
        public Show_Month(JPanel xPanel,JLabel jLabel,int trans){
            this.xPanel=xPanel;
            this.trans=trans;
            this.jLabel=jLabel;
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            if(trans==1)guiCal.toNextMonth();
            else if(trans==-1)guiCal.toLastMonth();
            else if(trans==0)guiCal.cal.setTime(new Date());
            try {
                guiCal.draw(xPanel,jLabel, guiCal.getYear(), guiCal.getMonth()-1);
            } catch (CustomizedException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
            
        } 
    }

    public GUI(){
        super("PIM with GUI");
        addWindowListener(new WindowAdapter(){
            @Override
            public void windowOpened(WindowEvent e){
                String name=JOptionPane.showInputDialog(GUI.this,
                "输入用户名",
                // "Register",3,
                "Default");
                if(name==null)name="default";
                User=new PIMCollection(name);
            }
        });

        setSize(1000, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        
        //菜单栏
        JMenuBar jMenuBar=new JMenuBar();
        setJMenuBar(jMenuBar);
        JMenu jMenu=new JMenu("菜单");//用于创建事项、文件导入导出
        JMenu jAdd=new JMenu("添加项目");
        JMenu jCheck=new JMenu("查看项目/编辑项目");

        //jMenu
        JMenuItem jSave=new JMenuItem("保存");
        JMenuItem jLoad=new JMenuItem("导入");
        JMenuItem jCal=new JMenuItem("查看月历");
        // JMenuItem jEdit=new JMenuItem("编辑项目");

        //jAdd
        JMenuItem jaddTodo=new JMenuItem("添加待办事项");
        JMenuItem jaddNote=new JMenuItem("添加备忘录");
        JMenuItem jaddContact=new JMenuItem("添加联系人");
        JMenuItem jaddAppointment=new JMenuItem("添加约会");
        //jCheck
        JMenuItem check_todo=new JMenuItem("查看待办事项");
        JMenuItem check_note=new JMenuItem("查看备忘录");
        JMenuItem check_appointment=new JMenuItem("查看约会");
        JMenuItem check_contact=new JMenuItem("查看联系人");

        //网格布局放月历，一个月最多6周，加上星期几的标识，共7行；一周7天，7列
        Container jPanel=getContentPane();  
        jPanel.setLayout(new BorderLayout(1,1));
        JPanel jPanel1=new JPanel(new BorderLayout(1,1));
        JPanel jPanel1_1=new JPanel();
        JPanel jPanel1_2=new JPanel(new GridLayout(0, 1));
        jPanel1.setPreferredSize(new Dimension(400, 40));
        JPanel jPanel2=new JPanel(new BorderLayout(1,1));
        
        JPanel jPanel2_1=new JPanel(new BorderLayout(1,1));
        JPanel jPanel2_2=new JPanel(new GridLayout(0,7,1,1));
        JButton jBack=new JButton("last month");
        JButton jNext=new JButton("next month");
        JLabel jThis=new JLabel();
        JLabel jCheckItems=new JLabel("项目");
        
        jPanel.setBackground(Color.BLACK);
        // jPanel1.setBackground(Color.BLACK);
        // jPanel1_1.setBackground(Color.GRAY);
        // jPanel1_2.setBackground(Color.WHITE);
        jPanel2.setBackground(Color.BLACK);
        // jPanel2_1.setBackground(Color.WHITE);
        
        jPanel1_1.add(jCheckItems);
        jPanel1.add(jPanel1_1,BorderLayout.NORTH);
        jPanel1.add(jPanel1_2,BorderLayout.CENTER);
        jPanel2_1.add(jBack,BorderLayout.WEST);
        jPanel2_1.add(jNext,BorderLayout.EAST);
        jPanel2_1.add(jThis,BorderLayout.CENTER);

        jPanel2.add(jPanel2_1,BorderLayout.NORTH);
        jPanel2.add(jPanel2_2,BorderLayout.CENTER);
        
        jPanel.add(jPanel1,BorderLayout.WEST);
        jPanel.add(jPanel2,BorderLayout.CENTER);

        
        jCheck.add(check_todo);
        jCheck.add(check_note);
        jCheck.add(check_contact);
        jCheck.add(check_appointment);

        jAdd.add(jaddTodo);
        jAdd.add(jaddNote);
        jAdd.add(jaddContact);
        jAdd.add(jaddAppointment);
        
        jMenu.add(jSave);
        jMenu.add(jLoad);
        jMenu.add(jCal);
        // jMenu.add(jEdit);

        jMenuBar.add(jMenu);  
        jMenuBar.add(jCheck);
        jMenuBar.add(jAdd);
        

        jaddNote.addActionListener(new EditNote(GUI.this));
        jaddTodo.addActionListener(new EditTodo(GUI.this));
        jaddAppointment.addActionListener(new EditAppointment(GUI.this));
        jaddContact.addActionListener(new EditContact(GUI.this));

        jSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String path=JOptionPane.showInputDialog(GUI.this,
                "保存至以下路径：",
                // "Save",3,
                User.name+".txt");
                if("".equals(path))path=User.name+".txt";
                else if(path!=null)User.Save(path);
            }
        });
        jLoad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String path=JOptionPane.showInputDialog(GUI.this,
                "从以下路径导入：",
                // "Load",3,
                User.name+".txt");
                if("".equals(path))path=User.name+".txt";
                else if(path!=null)try{
                    User.Load(path);
                    System.out.println("USER ITEMS"+User.Items.size());
                } catch (CustomizedException e1) {
                    //即使在Load代码中已经实现“如果没有这个文件就创建它”的功能
                    //但这里仍然有可能找不到系统指定的路径，比如一个空格根本不能作为文件路径
                    //甚至有因为文件名不正确而使程序崩溃的可能，如文件名.. 拒绝访问
                    //当然，可以通过设置文件名检查的方式排除异常，但这里暂不实现
                    //e1.printStackTrace();
                }
            }
        });
        jCal.addActionListener(new Show_Month(jPanel2_2,jThis,0));
        jNext.addActionListener(new Show_Month(jPanel2_2,jThis,1));
        jBack.addActionListener(new Show_Month(jPanel2_2,jThis,-1));
        check_todo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jPanel1_2.removeAll();
                try {
                    for(PIMEntity item:User.getTodos().Items){
                        JButton temp=new JButton(item.toString());
                        temp.addActionListener(new EditTodo(GUI.this,item));
                        jPanel1_2.add(temp);

                    }
                } catch (CustomizedException e1) {
                    e1.printStackTrace();
                }
                jPanel1_2.updateUI();
            }
        });
        check_note.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jPanel1_2.removeAll();
                try {
                    for(PIMEntity item:User.getNotes().Items){
                        JButton temp=new JButton(item.toString());
                        temp.addActionListener(new EditNote(GUI.this,item));
                        jPanel1_2.add(temp);

                    }
                } catch (CustomizedException e1) {
                    e1.printStackTrace();
                }
                jPanel1_2.updateUI();
            }
        });
        check_appointment.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jPanel1_2.removeAll();
                try {
                    for(PIMEntity item:User.getAppointments().Items){
                        JButton temp=new JButton(item.toString());
                        temp.addActionListener(new EditAppointment(GUI.this,item));
                        jPanel1_2.add(temp);

                    }
                } catch (CustomizedException e1) {
                    e1.printStackTrace();
                }
                jPanel1_2.updateUI();
            }
        });
        check_contact.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jPanel1_2.removeAll();
                try {
                    for(PIMEntity item:User.getContacts().Items){
                        JButton temp=new JButton(item.toString());
                        temp.addActionListener(new EditContact(GUI.this,item));
                        jPanel1_2.add(temp);

                    }
                } catch (CustomizedException e1) {
                    e1.printStackTrace();
                }
                jPanel1_2.updateUI();
            }
        });


        setVisible(true);
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.noddraw", "true");//防止输入法导致界面混乱
        new GUI();
        
    }
}