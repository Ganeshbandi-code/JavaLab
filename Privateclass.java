public class AccessModifier{
    private String name ="Nani";

    void details(){

        System.out.println("Name :" + name);
        Display obj = new Display();
        obj.method();
       // System.out.println("Number :" + A); error : cannot find symbol A
    }



    private class Display{
        int A =100;
        void method(){
          System.out.println("from the private class");
          System.out.println("Name :" +name);
          }
    }
}

class Privateclass{
    public static void main(String args[]){
        AccessModifier acc = new AccessModifier();
        acc.details();
        //System.out.println(obj1.name); error: name has private access in AccessModifier
    }
}