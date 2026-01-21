

public class Main{
     String name;
     String bankname;
     String branch;
     String acno;
     double balance;

  public Main(String name,String bankname,String branch,String acno,double startingblance){
    this.name=name;
     this.bankname=bankname;
     this.branch=branch;
     this.acno=acno;
     

     if(startingblance>=0){
        this.balance=startingblance;
     }
    else{
        System.out.println("Starting balnce should be positive,setting balance to 0. ");
      this.balance=0;
    }
}


public void Deposite(double amount){
    if (amount>=0){
        balance+=amount;
        System.out.println("Deposited $"+amount+" Succesfully");
    }
    else{
        System.out.println("Deposite amount  should be positive");
    }
}
public void Withdrawl(double amount){
    if(amount>=0){
    if(amount<=balance){
        balance-=amount;
         System.out.println("Withdrawl $"+amount+" Succesfully");
    }
    else{
         System.out.println("insuffisient fund,Wihdrawl failed");
    }}
    else{
         System.out.println("withdrawl amount  should be positive");
    }
}
public double GetBalance(){
    return balance;
}

public void DisplayAccountinfo(){
    System.out.println("!-------------Account Information-------------!");
    System.out.println("Account holder: "+name);
    System.out.println("Bank name: "+bankname);
    System.out.println("Branch: "+branch);
    System.out.println("Account number: "+acno);
    System.out.println("Total balance: $"+balance);

}
}



