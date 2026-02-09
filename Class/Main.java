class Students 
{ 
    String name; 
    String id; 
    String sub; 
    String versity; 
} 
 
class Teachers 
{ 
    String tname; 
    String course; 
    String number; 
    String gmail; 
 
} 
public class Main 
{ 
    public static void main(String[] args)  
    { 
        Students s1= new Students(); 
        s1.name="Raktim Bain"; 
        s1.id="242-35-560"; 
        s1.sub="Software Engineering(SWE)"; 
        s1.versity="Daffodil International University"; 
 
        Teachers t1=new Teachers(); 
        t1.tname="Ms.Tahmina Meem"; 
        t1.course="Object Oriented Programming"; 
        t1.number="01858014587"; 
        t1.gmail="tahminameem23@gmail.com"; 
 
        System.out.println("=======Student Informetion======="); 
        System.out.println("Name: "+s1.name+"\nID: "+s1.id+"\nSubject: "+s1.sub+"\nVersity: "+s1.versity+"\n"); 
        System.out.println("=======Feculty Informetion======="); 
        System.out.println("Teachers Name: "+t1.tname+"\nCourse: "+t1.course+"\nPhone Number: "+t1.number+"\nGmail: "+t1.gmail+"\n"); 
    } 
}