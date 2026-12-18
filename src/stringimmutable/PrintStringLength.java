package string_immutable;

public class PrintStringLength {
    public static void main (String[] args){
        String str = "Java";
        int count =0;
        for (int i=0; ;i++){
            try {
                str.charAt(i);
                count++;
            }
            catch (StringIndexOutOfBoundsException e){
                break;
            }
        }
        System.out.println("Length of String:" +count);
//        String str = "Java";
//        for (int i=str.length()-1;i>=0;i--){
//            System.out.println(str.charAt(i));
//        }
    }
}

