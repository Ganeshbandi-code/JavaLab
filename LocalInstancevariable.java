class LocalInstancevariable
{
  String name="mahesh"; // Instance variable that appeares to , methods 
  void Display()
  {
    int salary=50000;
    System.out.println("From display method")
    System.out.println("His name: "+name);
    System.out.println("His monthly salary: " +salary);
  }
  void Localcheek()
  {
    System.out.println("From LocalCheak method");
    System.out.println("His name is: +name);
    System.out.println("His salary: +salary);
  
 }
}
class VariableDemo
{
 public static void main(String[] args)
{
  LocalInstancevariable obj = new LocalInstance();
  obj.Display();
  obj.LocalCheek();
}
}
