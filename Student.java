import java.util.*;
/*class Student {
        String name;
        int rollno;
        int age;
        String department;
        int[] marks;
        double average;
        void average() {
            int sum=0;
            for(int i=0; i<marks.length; i++) {
                sum+=marks[i];
            }
            average = (double) sum/marks.length;
        }
        void display() {
            System.out.println("Name:" + name);
            System.out.println("Roll No:" + rollno);
            System.out.println("Age:" +age);
            System.out.println("Department:" + department);
            System.out.println("Marks:" + Arrays.toString(marks));
        }
        Student() {
            name = "Santhi";
            rollno = 251;
            age = 22;
            department = "CSE";
            marks = new int[] {99,100,100,100,100};
        }
        Student(String n, int r, int a) {
            this.name=n;
            this.rollno=r;
            this.age=a;
        }
        Student(Student s1) {
            this.name = s1.name;
            this.rollno = s1.rollno;
            this.age = s1.age;
        }
    public static void main(String[] args) {
          Student s1 = new Student();
          s1.display();
          Student s2 = new Student("Yazhini", 223, 22);
          s2.display();
          Student s3 = new Student(s1);
          s3.display();
    }    
}
class Student {

    String name;
    int age;
    int rollno;

    Student() {
        this("Ramya", 19);
        System.out.println("Default Constructor");
    }

    Student(String n, int a) {
        name = n;
        age = a;
        System.out.println("Parameterized Constructor");
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.display();
    }
}*/
import java.util.*;
class Student {
    String name;
    int age;
    int rollno;
    String dept;
    Student(String name, int age, int rollno, String dept) {
        this.name=name;
        this.age=age;
        this.rollno=rollno;
        this.dept=dept;
    }
    void display() {
        System.out.println("Name:" + name);
        System.out.println("Roll No:" + rollno);
        System.out.println("Age:" +age);
        System.out.println("Department:" + dept);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s[] = new Student[5];
        for(int i=0; i<s.length; i++) {
            
            s[i].name=sc.nextLine();
            s[i].rollno=sc.nextInt();
            s[i].age=sc.nextInt();
            sc.nextLine();
            s[i].dept=sc.nextLine();
            Student s[i] = new Student(String name, int age, int rollno, String dept);
        }
        for(int i=0; i<s.length; i++) {
            s[i].display();
        }
    }
}
