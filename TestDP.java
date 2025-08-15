class Square{
int d1,area;
Square(int d1)
{
this.d1=d1;
}
void findArea(){
area=d1*d1;
}
void dispArea(){
System.out.println("Area="+area);
}
void dispDim(){
System.out.println("D1="+d1);
}
}
class Rectangle extends Square
{ int d2;
Rectangle(int d1, int d2){
super(d1);
this.d2=d2;
}
void findArea(){
area=d1*d2;
}
void dispDim(){
super.dispDim();
System.out.println("D2="+d2);
}
}
class TestDP{
public static void main(String aegs[]){
Rectangle r1= new Rectangle(10,4);
r1.findArea();
r1.dispArea();
r1.dispDim();
}
}
