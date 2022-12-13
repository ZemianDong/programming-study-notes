import java.util.*;
class Book{
    static final Map<String,String[]> BOOK_COURSE_LIST=new HashMap<>();
    {   
        //预先设置好每门课程对应的教材
        BOOK_COURSE_LIST.put("Java", new String[]{"Thinking in Java","Java 8"});
        BOOK_COURSE_LIST.put("Python", new String[]{"Python Programming"});
        BOOK_COURSE_LIST.put("C++", new String[]{"C++ Programming"});
        BOOK_COURSE_LIST.put("Math", new String[]{"Higher Mathematics","Linear Algebra","Mathematical Statistics"});
    }
};

class Course extends Book{
    static final List COURSE_LIST=new ArrayList();
    {
        //可选课程
        COURSE_LIST.add("Java");
        COURSE_LIST.add("Python");
        COURSE_LIST.add("C++");
        COURSE_LIST.add("Math");
    }
    String course_name;
    public Course(){}
    public Course(String course){
        this.course_name=course;
    }
    
    protected Course __select_course(String course){
        return new Course(course);
    }
    public void show_books(){
        //打印该课程所需教材
        String[] books=BOOK_COURSE_LIST.get(course_name);
        System.out.print(books[0]);
        for(int i=1;i<books.length;i++){
            System.out.print(", "+books[i]);
        }
        
    }
}

class Student extends Course{
    String id;
    int num_of_my_courses;
    Course[] mycourses;
    public Student(String id,int num_of_my_courses){
        this.id=id;
        this.num_of_my_courses=num_of_my_courses;
        this.mycourses=new Course[num_of_my_courses];
        System.out.println("ID: "+id);
    }

    public void select_courses(String[] courses){
        //选课，若不可选择则跳过
        int i=1;
        for(String s:courses){
            if(Course.COURSE_LIST.contains(s)){

                this.mycourses[i-1]=__select_course(s);
                i++;
            }
            else{
                System.err.println("You cannot select this course: ["+s+"]");
                num_of_my_courses-=1;
            }
        }
    }

    public void show_books_of_all(){
        //打印所有课程所需书目
        for(int i=0;i<num_of_my_courses;i++){
            if(i==0)System.out.print("Books: ");
            else System.out.print("; ");
            mycourses[i].show_books();
        }
        System.out.println();
    }
    public void show_courses(){
        if(num_of_my_courses>0){

            System.out.print("Courses: "+mycourses[0].course_name);
            for(int i=1;i<num_of_my_courses;i++){
                System.out.print(", "+mycourses[i].course_name);
            }
            System.out.println();
        }
        else
            System.out.println("You don't select any courses.");
    }

}
public class CSS{
    public static void main(String[] args) {
        try{
            String[] course_name=Arrays.copyOfRange(args,1,args.length);
            int num_of_my_courses=args.length-1;
            Student x=new Student(args[0],num_of_my_courses);
            x.select_courses(course_name);
            x.show_courses();
            x.show_books_of_all();
        }catch(IllegalArgumentException e){
            System.out.println("You don't input your id and what courses to select.");
        }
    }
}