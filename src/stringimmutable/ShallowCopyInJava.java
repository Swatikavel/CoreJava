package string_immutable;

 class Course {
    String subject1;
    String subject2;
    String subject3;

    public Course(String subject1, String subject2, String subject3) {
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }
}
class Copies implements Cloneable{
    int id;
    String name;
    Course course;

    public Copies(int id, String name, Course course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }
// Default version of clone()method.It creates shallow copy of an object.
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
public class ShallowCopyInJava{
    public static void main (String[] args){
        Course Sc = new Course("History", "Math", "Hindi");
        Copies c = new Copies(111,"John", Sc);
        Copies c1 =null;
        try{
            //Creating a clone of Copies and assigning into student2
            c1=(Copies) c.clone();
        }
        catch (CloneNotSupportedException e){
            e.printStackTrace();
        }
        System.out.println(c.course.subject3);
        c1.course.subject3="Maths";
        System.out.println(c.course.subject3);
        }
    }
