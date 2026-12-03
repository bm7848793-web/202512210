public class main {
    public static void main(String[] args) {

    Student s1 = new Student("Aboode", 20, 15);

    System.out.println("Name: " + s1.getName());
    System.out.println("Age: " + s1.getAge());
    System.out.println("Grade: " + s1.getGrade());

    System.out.println("Passing: " + s1.isPassing());
}
}
