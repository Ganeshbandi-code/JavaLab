/** Non-staic metod  pass "hidden this keyword reference" to identify the method is non-static , where as staic method doesn't.
 * Static methods become available as soon as the class is loading without needing any object allocation on the Heap */

class StaticDemo{

   static String name ="Ravi"; // it can be referenced to both static and non-static variable
   int salary = 5000;// it can be referenced to only non -static variables

   static void counter(){      
        int count=10;
        System.out.println("from counter :" +count);
        System.out.println(" Name :"+name);
        // System.out.println("Salary :" + salary); error: non-static variable salary cannot be referenced from a static method
    }

    void display(){
        System.out.println("name :" + name);
        System.out.println("Salary :" + salary);
    }

}

class Staticmethod{
    public static void main(String args[])
    {
      StaticDemo obj =new StaticDemo();
      obj.counter();
      obj.display();
      StaticDemo.counter(); // calling the static method without obj class level method ..


    }
} 
