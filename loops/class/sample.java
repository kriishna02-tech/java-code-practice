class Student{
    String name;
    int age;

    Student(String n , int a){
        name=n;
        age=a;
    }

    void  show(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}
class sample{
    public static void main(){
        Student s=new  Student("Krishna kumar" ,19);
        // s.Student("Krishna kumar" ,19);
        s.show();
    }
}