public class TaxiLagbe{
  public String num;
  public String area;
  public int pass=0;
  public String list="";
  public int fare;
  
  public void storeInfo(String n, String a){
    num=n;
    area=a;
  }
  public void addPassenger(String n, int f){
    if (pass<4){
      list+=" "+n;
      fare+=f;
      System.out.println("Dear "+n+"! Welcome to TaxiLagbe");
      pass++;
    }
  }
  public void addPassenger(String n, int f, String nn, int ff){
    if (pass<4){
      list+=" "+n;
      fare+=f;
      list+=" "+nn;
      fare+=ff;
      System.out.println("Dear "+n+"! Welcome to TaxiLagbe");
      pass++;
      pass++;
      if(pass>=4){
      System.out.println("Taxi Full! No more passengers can be added");
    }
      
    }
    
  }
  public void printDetails(){
    System.out.println("Taxi number: " + num);
    System.out.println("This taxi can cover " + area +" area");
    System.out.println("Total Passenger: " + pass);
    System.out.println("Passenger Lists: " + list);
    System.out.println("Total collected fare: " + fare);
  }
}