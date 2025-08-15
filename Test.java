class Calculator{
String app="Calculator";
int res=0;
void add(int n1,int n2){

res=n1+n1;
System.out.println(res);

}
}
class  Test{
public static void main(String[] args){
Calculator c1=new Calculator();
System.out.println(c1.res);
Calculator c2=new Calculator();
c2.add(10,20);
}
}
