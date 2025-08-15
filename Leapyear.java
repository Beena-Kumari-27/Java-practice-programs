import java.util.*;
class Leapyear{
public static void main(String args[]){
int year;
 Scanner s= new Scanner(System.in);
year=s.nextInt();
System.out.println(year%400==0 && year%4==0||year%100!=100);


}
}