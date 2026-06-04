
public class EnumClass 
{
    enum Laptop 
{
    Macbook(2000) , HPVictus(1450) , DellInspiron(1000);
    private int price;

    Laptop(int price) 
    {
        this.price=price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
    public static void main(String[] args)
    {
        for (Laptop lap : Laptop.values())
        {
            System.out.println("Laptop: " + lap + "Prices: " + lap.getPrice());
        }
    }
}
