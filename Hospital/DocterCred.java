package Hospital;
public class DocterCred extends Doctor{
   public void Credential(){
      System.out.println("Fee = " + Fee + " | Access: public (Accessible everywhere: same class, same package, subclasses, and other packages)");
      System.out.println("Discount = " + Discount + " | Access: default (Accessible only inside the same class and same package)");
      System.out.println("Salary = " + Salary + " | Access: protected (Accessible in same class, same package, and subclasses in other packages)");
      //System.out.println("Age = " + Age + " | Access: private (Accessible ONLY inside this exact class)"); error: Age has private access in Doctor
      
   }
}