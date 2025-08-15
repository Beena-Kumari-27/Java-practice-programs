class AreaCalculator{
int getSquareArea( int side){
return (side*side);
}
int getRectangleArea(int length,int breadth){
return (length*breadth);
}
double getCircleArea(int radius){
return (3.14*(radius*radius));
}
}
class Ex35{
public static void main(String args[]){
AreaCalculator a= new AreaCalculator();
System.out.println(a.getSquareArea( 5));
System.out.println(a.getRectangleArea(5, 10));
System.out.println(a.getCircleArea(5));
}
}
