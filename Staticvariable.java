class StaticDemo
{
    String name;
    static int salary; //static variable which has life time sharing behaviour 
    // # salary variable shares the copy evry time when the object is created and it get effects all the objects.
    // static variable is class level varable which can be accessed by class 
    void Details()
    {
        System.out.println("Name:"+ name);
        System.out.println("Salary :" +salary);
    }
}

class Staticvariable
{
    public static void main(String args[])
    {
        StaticDemo obj1 =new StaticDemo();
        StaticDemo obj2 =new StaticDemo();
        obj1.name="Ravi";
        obj1.salary=5000;
        obj1.Details();
        obj2.name="Raju";
        obj2.salary=10000;
        obj2.Details();
        System.out.println("salary obj1:"+obj1.salary);


    }
}