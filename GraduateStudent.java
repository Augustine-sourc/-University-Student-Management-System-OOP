public class GraduateStudent extends Student{
    String researchTopic;
    GraduateStudent(String name,int age,int studentId,double gpa, String researchTopic){
        super(name, age, studentId, gpa);
        this.researchTopic = researchTopic;
    }

    void submitThesis(){
        System.out.println(name+" has submitted a thesis on "+researchTopic);
    }

    @Override
    void introduce(){
        System.out.println("Hi, I am "+name+", a graduate student researching "+researchTopic);
    }
}
