class Orderdriver 
{
public static void main (String args []) {

RestorantOrder order1 = new RestorantOrder();
order1.processOrder();
System.out.println("---------------------------");

RestorantOrder order2 = new RestorantOrder();

//order1.restourantName = " UDUPI";
order2.iteamName      = "VADA";
order2.orderQuantity = 0;
order2.processOrder();

}
}