import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

public class LearnStr {
    static void main(String[] args) {
        //we learn string
        //string is sequence of characters

        //now we learn string methods

        String s = "Hello World";
        String p = "   hello ayush      ";

        //.length()
        System.out.println(s.length());

        //.charAt(index)
        System.out.println(s.charAt(4));
        for (int i = 0; i < s.length()-1; i++) {
            System.out.println("string char is : " + s.charAt(i));
        }

        //subString(int bigIndex,int engIndex)
        System.out.println(s.substring(0,5));

        //.contains(charSequance)
        System.out.println(s.contains("java"));
        //.equal
        System.out.println("equal to = "+ s.equals(p));
        System.out.println("equal to = "+ s.equalsIgnoreCase("hello world"));
        //notes == that compare the location of the string

        //toUpperCase
        System.out.println(s.toUpperCase());
        //tpLowerCase
        System.out.println(s.toLowerCase());
        //trim
        System.out.println(p.trim());
        System.out.println(p.length());
        String k = p.trim();
        System.out.println(k.length());
        //split
        String []r = s.split("");
        System.out.println(Arrays.toString(r));
        //startwith
        System.out.println(s.startsWith("Hello"));
        //endWith
        System.out.println(s.endsWith("World"));
        //String.valueOf()
        int num = 123;
        String num1 = String.valueOf(num);
        System.out.println(num1);

        //toCharArray
        System.out.println(s.toCharArray());
        //isEmpty
        System.out.println(s.isEmpty());
        //isBlank
        String l = "";
        System.out.println(l.isBlank());
        System.out.println(l.isEmpty());
        //replace
        System.out.println(s.replace("World" , "Java"));
        System.out.println(s);

        //imutalble property
        s.toUpperCase();
        System.out.println(s); // Hello World

        s = s.toUpperCase();
        System.out.println(s); // HELLO WORLD


    }
}
