class InvalidException extends Exception{
InvalidException(){
System.out.println("invalid age");
}
}
class Main5{
public static void main(String args[]){
int age=14;
try{
if(age<18){
throw new InvalidAgeException();
}
}
catch(InvalidException e){
System.out.println(e);
}
}
}



