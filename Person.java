public class Person {
    String name;
    int age;

    Person(String name,int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void setName(String n){
        if(n == " " || n.isEmpty()){
            System.out.println("Please enter a name");
        }else{
            name = n;
        }
    }

    public void setAge(int a){
        if(age <= 0){
            System.out.println("Please enter a valid age");
        }else{
            age = a;
        }
    }

    void introduce(){
        System.out.println("Hi, I am "+name+" and I am "+age+ " years old.");
    }
}
