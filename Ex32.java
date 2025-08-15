class Ex32{
public static void main(String args[]){
int i;

int ar[]={1,2,3,4,5,6};
int temp=ar[0];
for( i=0;i<ar.length-1;i++){
ar[i]=ar[i+1];
}
ar[ar.length-1]=temp;
for(i=0;i<ar.length;i++){
System.out.println(ar[i]);
}
}
}

