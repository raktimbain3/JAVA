class students{ 
    String id; 
    String name; 
    int age; 
    String gender; 
    String versity; 
     
    students(){ 
        id="242-35-560"; 
        name="Raktim Bain"; 
        age=21; 
        gender="Male"; 
        versity="Daffodil International University"; 
    } 
} 
 
public class Main { 
  public static void main(String args[]) { 
      students s1= new students(); 
 
    System.out.println("======My Personal Informetion====="); 
    System.out.println("ID: "+s1.id); 
    System.out.println("Name: "+s1.name); 
    System.out.println("Age: "+s1.age); 
    System.out.println("Gender: "+s1.gender); 
    System.out.println("Institution: "+s1.versity); 
  } 
} 