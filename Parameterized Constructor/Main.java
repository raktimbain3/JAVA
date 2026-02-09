class students{ 
    String id; 
    String name; 
    int age; 
    String gender; 
    String versity; 
    students(String a, String b, int c, String d, String e){ 
        id=a; 
        name=b; 
        age=c; 
        gender=d; 
        versity=e; 
    } 
     
    void show(){ 
        System.out.println("======My Personal Informetion====="); 
        System.out.println("ID: "+id); 
        System.out.println("Name: "+name); 
        System.out.println("Age: "+age); 
        System.out.println("Gender: "+gender); 
        System.out.println("Institution: "+versity); 
    } 
} 
public class Main { 
    public static void main(String args[]) { 
    students s1= new students("242-35-560","Raktim Bain",21,"Male","Daffodil International University"); 
    s1.show(); 
    } 
}
