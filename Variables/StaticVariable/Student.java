public class Student{
    static String collegename = "SRIT";
    String name;
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Akshay";
        Student s2 = new Student();
        s2.name = "Akshaya";
        System.out.println(s1.name);
        System.out.println(s2.name);
        System.out.println(Student.collegename);
    }
}