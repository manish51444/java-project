import java.util.Scanner;
public class BankAccount{
public static void main (String[]args){
    Scanner input=new Scanner(System.in);
    System.out.println("Enter Account holder name");
    String name=input.nextLine();

    System.out.println("Enter Bank name");
    String bankname=input.nextLine();
    System.out.println("Enter Branch");
    String branch=input.nextLine();
    System.out.println("Enter Account number");
    String acno=input.nextLine();
    System.out.println("Enter Starting balance");
    double startingblance=input.nextDouble();
   
 
       
 Main ac=new Main(name,bankname,branch,acno,startingblance);
 
int choice;
    
       
 do{   
        System.out.println();        
      System.out.println("<----Menu---->");
        System.out.println("1. Deposite");
        System.out.println("2. Withdrawl");
        System.out.println("3. View balance");
        System.out.println("4. View bank information");
        System.out.println("5. Exit");
        System.out.print("Enter your choice:");
         choice =input.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter Amount");
                double deposit_amount=input.nextDouble();
                ac.Deposite(deposit_amount);
                break;
            case 2:
                 System.out.println("Enter Amount");
                double withdrawl_amount=input.nextDouble();
                ac.Withdrawl(withdrawl_amount);
                break;
                
                case 3:
               System.out.println("Current balance is :$"+ ac.GetBalance());
                break;
                case 4:
                System.out.println("Enter Amount");
                
                ac.DisplayAccountinfo();
                break;
                case 5:
                    System.out.println("Thank you for having our service.");
                    break;
                    default:
                        System.out.println("Invalid choice");
        }
 }
        while(choice!=5);
        input.close();
 }
}
 