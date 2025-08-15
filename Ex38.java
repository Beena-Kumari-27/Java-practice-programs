//For a user a login can be done with username and password or mobile and otp define user with login operation using method overloading if udser name is techlearn password id p123 and received otp 123
class User{
String username,password,phn,otp;
User(String usn,String pwd){
this.username=usn;
this.password=pwd;
System.out.println("User Details saved");
}
void Login( String usn,String pwd){
if(username equals(usn) && password equals(pwd)){
System.out.println("user Logged in");
}
else{
System.out.println("Invalid credentials");
}
}
void getOtp(String otp){
this.otp=otp;
}

void Login(String  ph, String topt){
if(ph equals(phn) && topt equals(otp)){
System.out.println("User logged in");
}
else{
System.out.println("Invalid details");
}
}
}
class Ex38{
public static void main(String args[]){
User u=new User("beena","abcdef");
}
}







