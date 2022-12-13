import java.util.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;

class Shape extends JFrame{
    String name;
    String type;
    Graphics graph;

    class MyPanel extends JPanel{
    }

    static final String[] ALL_TYPES={"Rectangle","Circle","Square"};
    public Shape(){
        setSize(600,600);
        // setVisible(true);
    }
    public Shape(String name){
        this.name=name;
    }
    static String get_type(Shape shape){
        return shape.type;
    }
    public void draw(int i){
        System.out.println(this.type+" \"" +this.name+"\"");
        setTitle("Number."+Integer.toString(i)+"  Type:"+this.type+"  Name:"+this.name);
    }
}

class Rectangle extends Shape{
    int l=0,w=0;
    public Rectangle(String name){
        this.name=name;
        this.type="Rectangle";
        System.out.println("Input length and width of rectangle: ");
        Scanner data=new Scanner(System.in);
        String[] str=data.nextLine().split(" ");
        this.l=Integer.parseInt(str[0]);
        this.w=Integer.parseInt(str[1]);
    }
    @Override
    public void paint(Graphics graph){
        super.paint(graph);
        graph=getGraphics();
        graph.drawRect(100, 100, l, w);

        setVisible(true);
    }
    @Override
    public void draw(int i){
        super.draw(i);
        graph=getGraphics();
        setVisible(true);
    }
}

class Circle extends Shape{
    int r=0;
    public Circle(String name){
        this.name=name;
        this.type="Circle";
        System.out.println("Input radius of circle: ");
        Scanner data=new Scanner(System.in);
        this.r=Integer.parseInt(data.nextLine());
    }
    @Override
    public void paint(Graphics graph){
        super.paint(graph);
        graph=getGraphics();
        graph.drawOval(100, 100, r, r);

        setVisible(true);
    }
    @Override
    public void draw(int i){
        super.draw(i);
        graph=getGraphics();
        setVisible(true);
    }
}

class Square extends Shape{
    int l=0;
    public Square(String name){
        this.name=name;
        this.type="Square";
        System.out.println("Input length of square: ");
        Scanner data=new Scanner(System.in);
        this.l=Integer.parseInt(data.nextLine());
    }
    @Override
    public void paint(Graphics graph){
        super.paint(graph);
        graph=getGraphics();
        graph.drawRect(100, 100, l, l);

        setVisible(true);
    }
    @Override
    public void draw(int i){
        super.draw(i);
        graph=getGraphics();
        setVisible(true);
    }
}

public class Test2{
    
    static ArrayList<Shape> myShapes=new ArrayList<>();
    
    static public Shape create_Instance(int type, String name){
        return switch(type){
            case  1 -> new Rectangle(name);
            case  2 -> new Circle(name);
            case  3 -> new Square(name);
            default -> new Shape();
        };
    }


    static public void retrieve(String name){
        for(Shape x:myShapes){
            if(name.equals(x.name)){
                System.out.println("Name:"+x.name+" Number:"+myShapes.indexOf(x));
                return;
            }
        }
        System.out.print("Can't find the shape["+name+"]");
    }
    static public void draw(String num_s){
        try{
            int num_int=Integer.parseInt(num_s);
            if(num_int<=myShapes.size()&&num_int>=0){
                for(int i=0;i<num_int;i++){
                    System.out.print(i+1+" ");
                    myShapes.get(i).draw(i);
                }
            }
            else{
                System.out.println("The number is above the size of List.");
            }
        }catch(Exception e){
            System.out.println("Your input is wrong.");
        }
    }

    static public void fun_menu(){
        System.out.println("Please enter your instruction:");
        int i=0;
        for(;i<Shape.ALL_TYPES.length;i++)
            System.out.printf("%d to create a %s\n",i+1,Shape.ALL_TYPES[i]);
        System.out.printf("%d to retrieve your shape\n",++i);
        System.out.printf("%d to draw your shape\n", ++i);
        System.out.printf("0 to exit.");
        while(true){
            System.out.print("\nEnter your instruction: ");
            Scanner ins=new Scanner(System.in);
            try
            {
                int j=ins.nextInt();
                if(j==0){
                    System.out.println("exit.");
                    System.exit(0);
                }
                else if(j==i){
                    System.out.print("input the number of the shape(count from 1): ");
                    draw(ins.next());
                }
                else if(j==i-1){
                    System.out.print("input the name of the shape to retrieve: ");
                    retrieve(ins.next());
                }
                else if(j<i-1&&j>0){
                    System.out.print("Name the shape: ");
                    myShapes.add(create_Instance(j, ins.next()));
                }
                else System.out.println("your order is wrong.");
            }catch(Exception e){
                System.out.println("your order is wrong.");
            }
        }
    }

    public static void main(String[] args) {
        fun_menu();
    }
}