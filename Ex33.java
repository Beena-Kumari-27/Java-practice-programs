class Ex33{
public static void main(String args[]){
int i,temp;
int ar[]={1,2,3,4,5,6};
temp= ar[ar.length-1];
for(i=ar.length-1;i>=1;i--){
ar[i]=ar[i-1];
}
ar[i]=temp;
for(i=0;i<ar.length;i++){
System.out.println(ar[i]);
}
}
}
