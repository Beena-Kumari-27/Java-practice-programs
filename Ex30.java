//LINEAR SEARCH

class Ex30{
public static void main(String args[]){
int key=5,i;
Boolean flag=false;
int ar[]={10,5,8,23,6};
for(i=0;i<ar.length;i++){
if(ar[i]==key){
flag=true;
             break;
}
}
if(flag=true){
System.out.println("Found at index"+i);
}
else{
System.out.println("not found");
}
}
}

