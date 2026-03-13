public class Student {

    private static int id = 1001;

    private String lastName;
    private String firstName;
    private double gpa;
    private int idNum;

    public Student(){
        this.firstName = "John";
        this.lastName = "Doe";
        this.gpa = 0;
        this.idNum = id;
        id ++;
    }

    public Student(String l, String f){
        this.firstName = f;
        this.lastName = l;
        this.gpa = this.generateGpa();
        this.idNum = id;
        id ++;
    }

    public String getName(){
        String s = "";
        s = s + this.firstName + " " + this.lastName;
        return s;
    }

    public double generateGpa(){
        double num = Math.random() * 3 + 1;
        num = ((int)(num * 100)) /100.0;
        return num;
    }

    public double getGpa(){
        return this.gpa;
    }

    public int getId(){
        return this.idNum;
    }

    public String toString(){
        return this.getName() + ", GPA = " + this.getGpa() + ", ID = " + this.getId();
    }
}
