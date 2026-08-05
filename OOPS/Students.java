package OOPS;


public class Students {
    //To Generate Unique roll numbers for each Student
    static int rollGenerator = 0;

    public static final String collegeName = "JIS University";
    String name;
    int roll;
    int age;
    private char grade;

    void print(){
        System.out.print("Name: " + name + " Roll: " + roll + " Age: " + age);
        System.out.println(" Grade: " + getGrade());
    }

    //Getter
    public char getGrade() {
        return grade;
    }
    //Setter
    public void setGrade(char grade){
        this.grade = grade;
    }

    //Default Constructor
    Students(){

    }

    //Paramiterized Constructors
    Students(String name,int age,char grade){
        this.name = name;
        this.age = age;
        
        setGrade(grade);
        //Generating Unique roll numbers for each Student
        this.roll = ++rollGenerator;

    }
}
