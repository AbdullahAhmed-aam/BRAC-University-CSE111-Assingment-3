public class Cart{
  public int num;
  public String[] item = new String [3];
  public double[] price = new double [3];
  public int c;
  public double dis;
  
  public void create_cart(int n){
    num=n;
  }
  public void addItem(String i, double p){
    if (c<3){
      item[c]=i;
      price[c]=p;
      c++;
      System.out.println(i + " added to cart " + num + ".");
      System.out.println("You have " + c + " item(s) in your cart now.");
    }
    else{
    System.out.println("You already have 3 items on your cart");
    }
  }
  
  public void addItem(Double p, String i){
    if (c<3){
      item[c]=i;
      price[c]=p;
      c++;
      System.out.println(i + " added to cart " + num + ".");
      System.out.println("You have " + c + " item(s) in your cart now.");
    }
    else{
    System.out.println("You already have 3 items on your cart");
    }
  }
  
  public void cartDetails(){
    System.out.println("Your cart(c" + num + ") : ");
        double t=0.0;
        for (int i=0;i<c;i++){
          System.out.println(item[i] + " - " + price[i]);
          t+=price[i];
        }
        double newPrice = t - (t * (dis / 100));
        System.out.println("Discount Applied: " + dis + "%");
        System.out.println("Total price: " + newPrice);
  }
  public void giveDiscount(double d) {
    dis = d;
  }
}
    