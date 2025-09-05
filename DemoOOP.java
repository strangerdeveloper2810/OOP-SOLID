public class DemoOOP {
    public static void main(String[] args) {
        Student studentA = new Student("Java", "OOP", "01/01/1990");

        Student studentB = new Student();
        studentB.setFullName("C#");
        studentB.setClassStudy("OOP");
        studentB.setDoB("01/02/1991");

        Principle principleA = new Principle("A", "No", "01/01/1950");
        Teacher teacherA = new Teacher("Ethan", "OOP", "01/01/1999");
        teacherA.calcSalary();
        teacherA.toSchool();
        principleA.calcSalary();
        principleA.toSchool();

    }
}

interface Action {
    void toSchool();
}
class Student {
    String fullName;
    String classStudy;
    String doB;

//    phương thức khởi tạo(constructor)

//    constructor có tham số
    public Student(String fullName, String classStudy, String doB) {
        this.fullName = fullName;
        this.classStudy = classStudy;
        this.doB = doB;
    }

    /*
     *  constructor không có tham số -> instance tạo từ constructor không có tham số muốn khởi tạo giá trị thì phải thông
     *  qua phương thức setter
     */
    public Student() {}

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getClassStudy() {
        return classStudy;
    }

    public void setClassStudy(String classStudy) {
        this.classStudy = classStudy;
    }

    public String getDoB() {
        return doB;
    }

    public void setDoB(String doB) {
        this.doB = doB;
    }


}

class Teacher extends Student  implements Action{
    String teachedClass;
    String role;

    public Teacher() {};
    public Teacher(String fullName, String classStudy, String dob) {
        super(fullName, classStudy, dob);// super là đại diện cho class cha(class cha của Teacher là Student)
    }

    public void calcSalary() {
        System.out.println("Teacher salary 20M");
    }

    @Override
    public void toSchool() {
        System.out.println("run to school");
    }
}

class Principle extends Teacher {
    String manage;

    public Principle() {}

    public Principle(String fullName, String classStudy, String dob) {
        super(fullName, classStudy, dob);
    }

    @Override
    public void calcSalary() {
        System.out.println("Principle salary 50M");
    }

    @Override
    public void toSchool() {
        System.out.println("run car to school");
    }

}