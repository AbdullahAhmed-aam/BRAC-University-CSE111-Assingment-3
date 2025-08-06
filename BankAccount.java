public class BankAccount{
  public String type = "Not Set";
  public int acc = 0;
  
  public String printDetails(){
    return ("Account No: " + acc + "\nType: " + type);
  }
  
  public void setInfo(int a, String t){
    type=t;
    acc=a;
    System.out.println("Account information updated!");
  }
}