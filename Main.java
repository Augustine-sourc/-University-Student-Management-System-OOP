public class Main {
    public static void main(String args[]){
        Person student1 = new Student("Augustine Frimpong",20,21115847,3.6);
        Person student2 = new GraduateStudent("Owusu Nana Yaw",20,21215147,2.4,"Solving environmental pollution");

        student1.introduce();
        student2.introduce();

        System.out.println(((Student) student1).isEligibleForScholarship());
        System.out.println(((Student) student2).isEligibleForScholarship());

        ((GraduateStudent) student2).submitThesis();
    }
}
