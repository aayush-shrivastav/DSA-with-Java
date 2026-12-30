// We learn Method(function) -> A method is a resuable block of code design to
// parform a specific task , it execute when called

// We laern topic likes (method
//1. Introduction to Methods
//2. Method Syntax
//3. Method Execution Flow
//4. Types of Methods
//5. Parameters vs Arguments
//6. Return Type and Return Statement
//7. Static vs Instance Methods
//8. Method Signature
//9. Method Overloading
//10. Variable Scope
//11. Pass by Value
//12. Variable Arguments (Varargs)
//13. Method Call Stack
//14. Access Modifiers



// Create a method printWelcomeMessage() that prints a greeting.

//public class methods {
//
//    // Create a method printWelcomeMessage() that prints a greeting.
//    static void printWelcomeMessage(){
//        System.out.println("Namashte App Kaise Hai");
//    }
//
//
//    //. Create a method add(int a, int b) that returns the sum.
//    static int add(int a, int b){
//        return a+b;
//
//    }
//
//    //Create a method isEven(int number) that returns true if the number is even
//    static boolean isEven(int num){
//      return num % 2 == 0;
//    }
//
//    //Create a method getMaximum(int a, int b) that returns the larger number.
//    static int getMaximum(int a, int b){
//        if(a>b){
//            return a;
//        }
//        else {
//            return b;
//        }
//    }
//
//    //Create a method calculatePercentage(int obtained, int total).
//    static double calculatePercentage(int obtained, int total){
//        double parcentage = ((double) obtained / total) * 100 ;
//        return parcentage;
//    }
//
//
//    //Create an overloaded method display() with one int parameter or one String parameter.
//    static void display(int number) {
//        System.out.println(number);
//    }
//
//    static void display(String message) {
//        System.out.println(message);
//    }
//
//
//    //Write a method updateValue(int x) and verify that the original variable in main() does not change.
//    static int updateValue(int a){
//        int upVal = a + 100;
//        return upVal;
//    }
//
//
//    static void main(String[] args) {
//        printWelcomeMessage();
//        int sum = add(3,2);
//        System.out.println(sum);
//        boolean isEven =   isEven(5);
//        System.out.println(isEven);
//
//        int max = getMaximum(3,5);
//        System.out.println("Largest number is:"+ max);
//
//        double parcentageIs = calculatePercentage(50,100);
//        System.out.println(parcentageIs + "%");
//
//        display(10);
//        display("Hello Ayush");
//
//        int a = 5;
//        System.out.println(a);
//        int updateValue = updateValue(a);
//        System.out.println(updateValue);
//        System.out.println(a);
//    }
//
//}