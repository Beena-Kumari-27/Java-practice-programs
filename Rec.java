abstract class Shape{
int d1,area;
Shape(){
d1=10;
area=0;
}
void displayDim(){
System.out.println(d1);
}
/*void displayDim1(){
super.displayDim();
System.out.println("d2="+d2);
}
*/
void displayArea()
{
System.out.println(area);
}
abstract void findArea();
}

 class Rec extends Shape{
int d2=10;
 void findArea(){
area=d1*d2;
}
void displayDim1(){
super.displayDim();
System.out.println("d2="+d2);
}
public static void main(String args[]){
Rec r =new Rec();
r.findArea();
r.displayDim1();
r.displayArea();
}
}
