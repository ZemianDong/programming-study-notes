
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;


public class MultiThread{
    // BankSystem mBankSystem=new BankSystem();
    int counter=3;
    //银行开号，银行共有两个账户
    BankSystem mBankSystem=new BankSystem();
    //假设3个用户都对User1账户操作
    SingleThread u=new SingleThread();
    Thread u1=new Thread(u);
    Thread u2=new Thread(u);
    Thread u3=new Thread(u);

    

    public static void main(String[] args) throws InterruptedException {
        MultiThread users=new MultiThread();
        users.u1.start();
        users.u2.start();
        users.u3.start();
    }

}

class SingleThread extends Thread{
    @Override
    public void run(){
    // synchronized(this){
        // System.out.println("----------User"+count+"-------------");
        String usr=Thread.currentThread().getName()+": ";
        System.out.println(usr+"Welcome to use our Bank System.\n1 to login.\n0 to exit.");
        while(!isInterrupted()){
            BANK:
            System.out.println(usr+"[System]Please enter your instruction:");
            Scanner ins=new Scanner(System.in);
            try{
            int i=ins.nextInt();
            switch(i){
                case 0:{
                    // System.exit(0);
                    this.interrupt();
                    System.out.println(usr+"Exit.");
                    break;
                }
                
                case 1:
                {
                    BankAccount myAccount=BankSystem.login(0,usr);
                    System.out.println(usr+"Now submit your operation:\n"
                    +"1 to deposit.\n2 to withdraw.\n3 to transfer.\n"+
                    "4 to show your balance.\n5 to check access record.\n"+
                    "6 to change username.\n0 to exit.");
                    ACCOUNT:
                    while(true){
                        Thread.sleep(3000);
                        synchronized(this){System.out.println(usr+"[Account]Please enter your instruction:");
                        
                        usr=Thread.currentThread().getName()+": ";
                        myAccount.setUsr(usr);
                        try{
                            int j=ins.nextInt();
                            switch(j){
                                case 1:
                                System.out.print(usr+"How much money do you want to deposit: ");
                                double money_deposit=ins.nextDouble();
                                myAccount.deposit(money_deposit);
                                break;
                                case 2:
                                System.out.print(usr+"How much money do you want to withdraw: ");
                                double money_withdraw=ins.nextDouble();
                                myAccount.withdraw(money_withdraw);
                                break;
                                case 3:
                                System.out.println(usr+"Please input the account number which you want to transfer:");
                                int k=ins.nextInt();
                                System.out.print(usr+"How much money do you want to transfer: ");
                                double money_transfer=ins.nextDouble();
                                myAccount.transfer(k, money_transfer);
                                break;
                                case 4:
                                myAccount.show_balance();
                                break;
                                case 5:
                                System.out.println(usr+"Here are your access records:");
                                int count=1;
                                for(String l:myAccount.log){
                                    System.out.println(count+": "+l);
                                    count++;
                                }
                                break;
                                case 6:
                                System.out.println(usr+"Input new username you want to change: ");
                                myAccount.change_name(ins.next());
                                break;
                                
                                case 0:{
                                    this.interrupt();
                                    System.out.println(usr+"Exit.");
                                    break ACCOUNT;
                                }
                            }
                        }catch(InputMismatchException e){
                            System.out.println(usr+"Your instruction is wrong.");
                            ins=new Scanner(System.in);
                        }}
                    }
                }
            }
        }catch(Exception e){
            System.out.println(usr+"Your order is wrong.");
        }
    }

    }
// }
}



class CheckingAccount{
    public static void check_negative_deposit(double money){
        if(money<0)throw new IllegalArgumentException();
    }

    public static void check_overdrawn(double balance, double withdraw){
        if(withdraw>balance)throw new IllegalArgumentException();
    }
}

class BankSystem{
    static ArrayList<BankAccount> Accounts=new ArrayList<>();
    public BankSystem(){
        register("Acc1");
        register("Acc2");
        register("Acc3");

    }
    static public void register(String name){
        System.out.println("Registration completed.");
        int card_number=Accounts.size();
        Accounts.add(new BankAccount(card_number,name));
        System.out.println("Your bank card number is ["+card_number+"].");
    }

    static public BankAccount login(int card_number,String usr){
        for(BankAccount user:Accounts){
            if(user.card_number==card_number){
                System.out.println(usr+"Login succeeded.");
                user.setUsr(usr);
                return user;
            }
        }
        System.out.println(usr+"Login failed.");
        return null;
    }
}

class BankAccount{
    String username;
    String usr;
    int card_number;
    double balance;
    ArrayBlockingQueue<String> log=new ArrayBlockingQueue<>(6);
    
    public BankAccount(){}
    public BankAccount(int number,String name){
        this.card_number=number;
        this.username=name;
    }
    public void setUsr(String usr){
        this.usr=usr;
    }
    public void show_balance(){
        System.out.println(usr+"Your balance is "+balance);
    }
    public void change_name(String name){
        System.out.println(usr+"Your username has changed from ["+this.username+"] to ["+name+"]");
        this.username=name;
    }
    public void logged(String log_str){
        if(log.offer(log_str)){}
        else{
                log.remove();
                log.offer(log_str);
        }
    }
    public boolean transfer(int card_number,double money){
        for(BankAccount iter:BankSystem.Accounts){
            if(card_number==iter.card_number){
                try{
                    CheckingAccount.check_overdrawn(this.balance, money);
                }catch(IllegalArgumentException e){
                    System.out.println(usr+"You don't have enough money.");
                    return false;
                }
                this.balance-=money;
                iter.balance+=money;
                this.logged(usr+"You had transfer "+money+" to the account["+iter.card_number+"], now your balance is "+this.balance);
                iter.logged(usr+"You have received a remittance "+money+"from account["+this.card_number+"] and now your balance is "+iter.balance);
                return true;
            }
        }                
        System.out.println(usr+"There is no such an Account whose card number is ["+card_number+"]");
        return false;
    }

    public void deposit(double money){
        try{
            CheckingAccount.check_negative_deposit(money);
        }catch(IllegalArgumentException e){
            System.out.println(usr+"Your deposited amount should be positive.");
            return;
        }
        this.balance+=money;
        System.out.println(usr+"Deposit succeeded.");
        logged(usr+"You had deposited "+money+" into your account, now your balance is "+balance);
    }
    public boolean withdraw(double money){
        try{
            CheckingAccount.check_overdrawn(this.balance, money);
        }catch(IllegalArgumentException e){
            System.out.println(usr+"You can't withdraw money which exteeds your balance.");
            return false;
        }
        this.balance-=money;
        System.out.println(usr+"Withdrawal succeeded.");
        logged(usr+"You had withdraw "+money+" from your account, now your balance is "+balance);
        return true;
    }
}
