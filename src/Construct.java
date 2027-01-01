//public class Construct {
//    static void main(String[] args) {
//        Students s1 = new Students();
//        Students s2 = new Students("ayush");
//        Students s3 = new Students("ayush",22);
//        Students s4 = new Students("ayush",22,101);
//
//        //s1
//        System.out.println(s1.name);
//        //s2
//        System.out.println(s2.name);
//        System.out.println(s2.age);
//        //s3
//        System.out.println(s3.name);
//        System.out.println(s3.age);
//        System.out.println(s3.rollNo);
//        //s4
//        System.out.println(s4.name);
//        System.out.println(s4.age);
//        System.out.println(s4.rollNo);
//
//
//////        Students s2 = new Students(s1);
////        System.out.println(s1.name);
////        System.out.println(s1.age);
////        System.out.println(s1.rollNo);
////        System.out.println("copy constructor Start");
////        System.out.println(s2.name);
////        System.out.println(s2.age);
////        System.out.println(s2.rollNo);
//
//    }
//
//}
//
////class Students{
////    String name;
////    int age ;
////    int rollNo;
////
////    //default constructor
////    Students(){}    // ans null , 0 , 0 hoga
////}
//
//class Students{
//    String name;
//    int age ;
//    int rollNo;
//
//    //Parameterize Constructor
////    Students(String name, int age, int rollNo){
////        this.name = name;
////        this.age = age;
////        this.rollNo = rollNo;
////    }
////
////    //copy constructor
////    Students(Students s){
////        this.name = s.name;
////        this.age = s.age;
////        this.rollNo = s.rollNo;
////    }
//
//    //constructor overloading -> chaining
//    Students(){
//        this("unknown");
//    }
//
//    Students(String name){
//        this(name,0);
//    }
//    Students(String name, int age){
//        this(name,age,0);
//    }
//    Students(String name, int age, int rollNo){
//        this.name = name;
//        this.age= age;
//        this.rollNo = rollNo; // if i pass name only first constructor call , if i pass name and age then 2 numeber constructor call , if i passes name and age and also rollno then 3 number constructor call automatically;
//        //this called constructor overloading
//
//    }
//}
