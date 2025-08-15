import java.util.*;
class formAlternatingString{
  public static int maxSum(String b, int [] worth){
    int n=b.length();
    int dp=0,dp1=0;
    for(int i=0;i<n;i++){
      if(b.charAt(i)=='0'){
        dp=Math.max(dp,dp1+worth[i]);
      }else{
        dp1=Math.max(dp1,dp+worth[i]);
      }
    }
    return Math.max(dp,dp1);
  }
  public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    String b= s.nextLine();
    String [] worthStrings=s.nextLine().split(" ");
    int n=b.length();
    int[] worth=new int[n];
    for(int i=0;i<n;i++){
      worth[i]=Integer.parseInt(worthStrings[i]);
    }
    int sum=maxSum(b,worth);
int total=0;
for(int w:worth){
total+=w;
}
int rsum=total-sum;

    System.out.println(rsum);
    s.close();
  }
}