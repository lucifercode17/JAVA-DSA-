package OPPS.L1_Opps;



public class classes {
  public static void main(String[] args) {
    Student s1 = new Student();
    Student s2 = new Student("rahul",26,56f);
    // s1.Name = "dheeraj kumar ";
    // s1.RollNo = 45;
    // s1.marks =  69.52f;
    System.out.println(s1.Name);
    System.out.println(s1.RollNo);
    System.out.println(s1.marks);
    System.out.println(s2.Name);
    System.out.println(s2.RollNo);
    System.out.println(s2.marks);
    
  }
  
}
class Student {
  String Name;
  int RollNo;
  float marks;

  void greeting(){
    System.out.println("hello " + this.Name);
  }

  // Student (){ // constructer
  //   this.Name = "dheeraj kumar";
  //   this.RollNo = 25;
  //   this.marks = 56f;
  // }

  // constructer  with parameter 
  Student(String name, int RollNo, float marks){
    this.Name = name;
    this.RollNo = RollNo;
    this.marks = marks;
  }

  // the above two are called as constructor overloading (polymophism ) 

  // calling one counstructor from another constructer 
  Student() {
    this("default name ",266 , 59f);
  }

  @Override
  protected void finalize() throws Throwable {
    // TODO Auto-generated method stub
    System.out.println("the object is destroyed");
  }

  



   
}

 
