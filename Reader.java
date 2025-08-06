public class Reader{
  public String name="New User";
  public int capacity =0;
  public String[] book= new String[0];
  public int c=0;
  
  public String createReader(String n, int c){
    name=n;
    capacity=c;
    book= new String [c];
    c=0;
    return "A new reader is created!";
  }
  
  public void addBook(String b){
    if (c<capacity){
      book[c]=b;
      c++;
    }
    else{
      System.out.println("No more capacity");
    }
  }
  
  public void readerInfo(){
    System.out.println("Name: " + name);
    System.out.println("Capacity: " + capacity);
    System.out.println("Books: ");
    if (c == 0) {
      System.out.println("No books added yet");
    }
    else{
      for(int i=0;i<c;i++){
        System.out.println("Book " + (i + 1) + ": " + book[i]);
      }
    }
  }
}