import java.util.*;
public class MinimizeNumber {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int a[]=new int[n];
for(int i=0;i<n;i++){
    a[i]=sc.nextInt();
}
int count = 0;
for(int i=0;i<n+count;i++){
    int count1 =0;
    for(int j=0;j<n;j++){
        if(a[j] % 2==0){
             count1++;
             int temp=a[j]/2;
             a[j]=temp;
        }
        else{
            count1--;
        }
    }
    if(count1==n){
        count++;
    }
}
System.out.println(count);
    
}}