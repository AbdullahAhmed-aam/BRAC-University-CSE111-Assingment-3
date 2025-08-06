public class Shelf{
  public int capacity;
  public int num;
  
  public void showDetails(){
    System.out.println("Shelf capacity: "+capacity);
    System.out.println("Number of books: "+num);
  }
  public void addBooks(int x){
    
    if(capacity==0){
      System.out.println("Zero capacity. Cannot add books.");
    }
    if(x>(capacity-num)&& capacity!=0){
      System.out.println("Exceeds capacity");
    }
    if (x<(capacity-num)){
      num+=x;
      System.out.println(x+ " books added to shelf");
    }
  }
}