 interface InterfaceExamples {
    void Demo(); // Interface methods do not have body.
}
 interface Show{
void Show();
}
class Access implements InterfaceExamples,Show {
    public void Demo() {
        System.out.println("Demo of Interface Class");
    }

    public void Show() {
        System.out.println("Show the both interface implement");
    }
}
public class InterfaceMain{
    public static void main(String[] args) {
        Access a = new Access();
        a.Demo();
        a.Show();
    }
}