//ascending order or not 
class Ex31{
public static void main(String args[]){
int i,j;
int temp;
 int a[]={12,34,56,6,78};
for(i=0;i<a.length-1;i++){
for(j=1;j<i;j++){
if(a[j]<a[i]){
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
for(i=0;i<a.length;i++){
System.out.print(a[i]);
}
}
}


//for(i=0;i<ar.length-1&&ar[i]<ar[i+1];i++)