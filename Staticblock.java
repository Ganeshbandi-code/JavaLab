/**static block act as temporary workspace tools to compute, read, or validate data 
 * the varibles crreted inside the static block destroyed after execution of static block is completed 
 * static block is stores on  to the heap when class is loaded by JVM then main*/

class Staticblock{
    static{
    System.out.println("1 from Staticblock");
    
}
   public static void main(String[] args){
        System.out.println("from main creation");
        //System.out.println("from static:" + A);  cannot find symbol
    
    }
}