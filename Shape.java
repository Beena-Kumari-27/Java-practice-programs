abstract class Shape{
int d1,area;
Shape(){
d1=10;
area=0;
}
void displayDim(){
System.out.println(d1);
}
void displayArea()
{
System.out.println(area);
}
abstract void findArea();
}
class Ab{
public static void main(){
Shape s =new Shape();
s.displayDim();
s.displayArea();
}
}