public class Student extends Person{
    int studentId;
    double gpa;

    Student(String name,int age,int studentId,double gpa){
        super(name,age);
        this.studentId = studentId;
        this.gpa = gpa;
    }

    public int getStudentId(){
        return studentId;
    }

    public double getGpa(){
        return gpa;
    }

    public boolean isEligibleForScholarship(){
        return gpa >= 3.5;
    }

    @Override
    void introduce() {
        System.out.println("Hi, I am "+name+", a student with ID "+studentId+" and a GPA of "+gpa);
    }
}
