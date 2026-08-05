package OOPS;
import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Students obj1 = new Students();

        obj1.name = "Sailen"; obj1.age = 24; obj1.roll = 57;
        //obj1.print();

        //calling getter & setters
        //obj1.setGrade('A');
        //System.out.println(obj1.getGrade());;

        System.out.println(Students.collegeName);

        Students obj2 = new Students("Arko Mondal",25,'O');
        Students obj3 = new Students("Rahul Sharma",21, 'P');
        Students obj4 = new Students("Ankita", 23, 'B');
        Students obj5 = new Students("Puja Pal", 19, 'C');

        obj2.print();
        obj3.print();
        obj4.print();
        obj5.print();


        sc.close();
    }
}