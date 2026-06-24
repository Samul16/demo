class student
{
    int id;
    String name;
    student (int i,String n)
    {
        id=i;
        name=n;
    }
    void display()
    {
        System.out.println(id+""+name);
    }
    public static void main(String[] args) {
        student stu1=new student(111,"ram");
        student stu2=new student(222,"sam");
        stu1.display();
        stu2.display();
    }
}