class Student{ 
    private String id; 
    private String name; 
    private double cgpa; 
    public void insert_record(String x, String y, double z){ 
        id=x; 
        name=y; 
        cgpa=z; 
    } 
    public void display_record(){ 
        System.out.println("ID: "+id); 
        System.out.println("Name: "+name); 
        System.out.println("cGPA: "+cgpa); 
    } 
} 
public class Main{ 
    public static void main(String[] args){ 
    Student s1 = new Student(); 
    s1.insert_record("242-35-560","Raktim Bain",3.50); 
    s1.display_record(); 
    } 
} 