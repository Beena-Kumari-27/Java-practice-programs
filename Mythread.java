//Implementing threads
import java.lang.*;
class Book {
String content="This is java Book";
public void read(){
String words[]=content.split(" ");
for(String s:words){
System.out.println(s);
try{
Thread.sleep(1000);
}
catch(Exception e){


}
}
}}
class Student extends Thread{
String name;
Book b1;	
Student(String name){
this.name=name;
}

Student( String name,Book b1){
this.name=name;
this.b1=b1;
}
public void run(){
System.out.println(name);
b1.read();
System.out.println(name +"finished reading");
}
}


class Mythread{
public static void main(String args[]){
Book b1=new Book();
Student st=new Student("ABC",b1);
st.start();

}
}
