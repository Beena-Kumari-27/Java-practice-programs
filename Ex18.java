class Ex18{
public static void main(String args[]){
int amt=25000;
int bal=23000;
if(amt>bal){
System.out.println("Insufficient funds");
}
else if(amt%100!=0  ){
System.out.println("Innvalid Denominations");
}
else if(amt>20000){
System.out.println("Daily limit Exceeded");
}
else{
System.out.println("Collect your funds");
}
}
}
