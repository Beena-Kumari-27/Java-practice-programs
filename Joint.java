class Jointhread extends Thread{
int i;
public void run(){
for(i=0;i<6;i++){
System.out.println("Thread"+i);
}try{
Thread.sleep(1000);
}
catch(Exception e){
System.out.println(e);
}
}
}



class Joint{
public static void main(String args[]){
int i;
Jointhread j1=new Jointhread();
Jointhread j2=new Jointhread();
j1.start();
try{
j1.join();
}
catch(Exception e){
System.out.println(e);
}
j2.start();
}
}
