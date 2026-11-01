package encapsulation;

public class InheritanceInEncapsulation {
    private String name;

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}
class Employee extends InheritanceInEncapsulation{
    void display(){
        System.out.println(getName());
    }
}
class Access {
    public static void main (String[] args){
        Employee e = new Employee();
        e.setName("Rahul");
        System.out.println(e.getName());
    }
}