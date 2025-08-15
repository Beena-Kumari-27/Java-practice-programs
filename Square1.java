abstract class Shape{
int d1,area;
Shape(int d1){
this.d1=d1;
}
void dispArea(){
System.out.println(area);
}
void dispDim(){
System.out.println(d1);
}
abstract void findArea();
}
class Square1 extends Shape{
Square1(int x){
super(x);
}
void findArea(){
int area =d1*d1;
}
public static void main(String args[]){
Square s=new Square(5);
s.findArea();

s.dispDim();
s.dispArea();
}
}

