public class Student{
  public String name="Not Set";
  public double cgpa=0.0;
  public String dept="CSE";
  public int credit=9;
  public String ss="Not Set";
  
  public void showDetails(){
    System.out.println("Name: " + name);
    System.out.println("Department: " + dept);
    System.out.println("CGPA: " + cgpa);
    System.out.println("Credits: " + credit);
    System.out.println("Scholarship Status: " + ss);
  }
  public void updateDetails(String n, double x){
    name=n;
    cgpa=x;
  }
  public void updateDetails(String n, double x, int y){
    name=n;
    cgpa=x;
    credit=y;
  }
  public void updateDetails(String n, double x, int y, String d){
    name=n;
    cgpa=x;
    credit=y;
    dept=d;
  }
  
  public void checkScholarshipEligibility(){
    if(cgpa>=3.5 && credit>10){
      if(cgpa>=3.5 && cgpa<3.7){
        System.out.println(name+" is eligible for Need based scholarship");
      ss="Need based scholarship";
      }
      if(cgpa >=3.7){
        System.out.println(name+" is eligible for Merit based scholarship");
      ss="Merit based scholarship";
      }
    }
    else{System.out.println(name+" is not eligible scholarship");
    ss="No scholarship";
    }
  }
}