//prime number or not with using only two variable
class Ex19{
public static void main(String arags[]){
int n=20;
int i;
for(i=2;i<n/2;i++){
if(n%i==0){
break;
}
}

if(i>n/2){
System.out.println(n+"is a prime number");
}
else{
System.out.println(n+"is not a prime number");

}
}
} 
=============================
