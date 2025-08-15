class Functions{
void display(){
System.out.println("hello world");
}
static void displayMsg( String name){
System.out.println("hello "+name);
}
boolean validateAge(int age){
if(age>18){
return true;
}
else{
return false;
}
}
}
class Ex34{
public static void main(String args[]){
Functions f=new Functions();
f.display();
f.displayMsg("Rahul");
f.validateAge(18);
}
}



