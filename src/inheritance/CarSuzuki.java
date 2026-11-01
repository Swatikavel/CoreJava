package inheritance;

class Brand {
   public void BrandMethod(){
        System.out.println("Method of Brand Class");

    }
}
class Suzuki extends Brand{
   public void BrandMethod(){
        System.out.println("Suzuki is Brand of Vehicle");
    }
}
public class CarSuzuki {      // Parent class
    public static void main (String[]args){
        Brand b = new Suzuki();
        b.BrandMethod();
    }

}
