public class Shape{
  public String shape;
  public double area;
  
  public void setParameters( String s, int r){
    shape = s;
    area = (Math.PI*r*r);
  }
  public void setParameters( String s, double x, double y){
    shape = s;
    if (s=="Triangle"){
      area = (.5*x*y);
    }
    if(s=="Rectangle"){
      area = (x*y);
    }
  }
  public String details(){
    return ("Shape Name: "+shape+"\nArea:"+ area);
  }
}
  