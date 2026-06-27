import java.util.Scanner;
public class sumoffirstNnumbers {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value of N");
        int N = sc.nextInt();
        int sum= 0;
        for(int i=0 ; i<=N;i++){
            sum=sum+i;
        }
        System.out.println(sum);

    }
}
