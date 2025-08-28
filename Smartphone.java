import java.util.*;
public class Smartphonediscount
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the price of the phone");
        double price = sc.nextDouble();
        double discount=0.0;
        if (price >= 20000 && price <= 35000)
        { discount = 5.0;}
    if (price >=35001 && price <=50000)
    {discount = 7.5;}
    if (price>=50001 && price<=100000)
    {discount = 10.0;}
    if (price>=100000)
    {discount= 20.0;}
    double discountrate = (discount/100)*price;
    double netamount= price - discountrate;
    System.out.println("Net amount to be paid="+netamount);
}
}
