//Deafault constructor
class Font{
int size;
String face;
Font(){
size=10;
face="Aerial";
System.out.println("Font Is constructed");
System.out.println("properties are"+size +face);
}
//changing properties
void setFont(int sz,String fc){
size=sz;
face=fc;
System.out.println("Font changed");

}
void viewFont(){
System.out.println("sfont size="+size);
System.out.println("font face="+face);
}
public static void main(String args[]){

Font f=new Font();
Font f1=new Font();

}
}