public class book {
    private String title;
    private int year;
    private double price;


    public book(){
       title="laskar pelangi";
       year=2005;
       price=30000;
    }

    public book(String title,int year,double price){
        this.title=title;
        this.year=year;
        this.price=price;
    }
    public String gettitle(){
        return title;
    }
    public String settitle(){
        return this.title=title;
    }
    public int getyear(){
        return year;
    }
    public int setyear(){
        return this.year=year;
    
    }
    public double getprice(){
        return price;
    }
    public double setprice(){
        return this.price=price;
    }

    public void display() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'display'");
    }
}
