public class Library{
  public int max;
  public String[] cap = new String [50];
  public int s=0;
  
  
  public void setBookCapacity(int x){
    max=x;
  }
  
  public void addBook(String n){
    if (s<max){
      cap[s]=n;
      System.out.println("Book '"+n+" added to the library");
      s++;
    }
    else if (s>=max){
      System.out.println("Exceeds maximum capacity. You can't add more than "+max+" books");
    }
  }
  public void printDetail(){
    System.out.println("Maximum Capacity: "+max);
    System.out.println("Total Books: "+s);
    System.out.println("Book list:");
    for (int i=0;i<s;i++){
      System.out.println(cap[i]);
    }
  }
}
  