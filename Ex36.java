class Ladder{
int foot,top;

void setProperties(int ft,int tp){
foot=ft;
top=tp;
System.out.println("Prop set");
System.out.println("foot="+foot);
System.out.println("top="+top);

}
void viewProperties(){
System.out.println("foot="+foot);
System.out.println("top="+top);
}
}
class Ex36{
public static void main(String args[]){
Ladder l1=new Ladder();
Ladder l2=new Ladder();
l1.setProperties(5,20);
l1.viewProperties();
l2.viewProperties();
l2.setProperties(3,7);


}
}


