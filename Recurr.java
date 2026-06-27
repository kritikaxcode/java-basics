
import java.util.Scanner;
public class Recurr {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int num = sc.nextInt();
        System.out.println("enter digit to be repeat");
        int digit= sc.nextInt();
        int count = 0;
        while (num>0){
            
            int rem= num%10;
           num=num/10;
            if (rem== digit ){
              
                count++;
 
            }
           
        } 
          System.out.println(count);
    }
}
