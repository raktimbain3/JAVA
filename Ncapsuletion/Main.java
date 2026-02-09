class students{ 
   private String id; 
   private String name; 
   private int age; 
   private String gender; 
   private String versity; 
     
    public void setid(String id){ 
        this.id=id; 
    } 
    public String getid(){ 
        return id; 
    } 
    public void setname(String name){ 
        this.name=name; 
    } 
    public String getname(){ 
        return name; 
    } 
    public void setage(int age){ 
        this.age=age; 
    } 
    public int getage(){ 
        return age; 
    } 
    public void setgender(String gender){ 
        this.gender=gender; 
    } 
    public String getgender(){ 
        return gender; 
    } 
    public void setversity(String versity){ 
        this.versity=versity; 
    } 
    public String getversity(){ 
        return versity; 
    } 
} 
public class Main { 
  public static void main(String args[]) { 
      students s= new students(); 
      s.setid("242-35-560"); 
      s.setname("Raktim Bain"); 
      s.setage(21); 
      s.setgender("Male"); 
      s.setversity("Daffodil International University"); 
 
    System.out.println("======My Personal Informetion====="); 
    System.out.println("ID: "+s.getid()); 
    System.out.println("Name: "+s.getname()); 
    System.out.println("Age: "+s.getage()); 
    System.out.println("Gender: "+s.getgender()); 
    System.out.println("Institution: "+s.getversity()); 
  } 
} 