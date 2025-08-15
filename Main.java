class Num extends Thread{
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



class Main{
public static void main(String args[]){
int i;
Num n=new Num();
n.setDaemon(true);
n.start();
for(i=0;i<3;i++){
System.out.println("Main"+i);
}
}
}

