import java.io.Console;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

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
    static public void register(){
        Scanner data=new Scanner(System.in);
        System.out.print("Please set your username: ");
        String name=data.nextLine();
        Console cons=System.console();
        String passward;
        while(true){
            passward=String.valueOf(cons.readPassword("Please set your password: "));

            if(passward.equals(String.valueOf(cons.readPassword("Please re-enter your password: ")))){
                break;
            }
            else{
                System.out.println("The two passwords you entered were different, please set again.");
            }
        }
        System.out.println("Registration completed.");
        int card_number=Accounts.size();
        Accounts.add(new BankAccount(card_number,name,passward));
        System.out.println("Your bank card number is ["+card_number+"].");
    }

    static public BankAccount login(){
        Scanner data=new Scanner(System.in);
        while(true){
            System.out.print("Please enter your bank card number: ");
            int card_number=data.nextInt();
            Console cons=System.console();
            String passward;
            passward=String.valueOf(cons.readPassword("Please enter your password: "));
            if(card_number>=Accounts.size()){
                System.out.println("Your card number or the passwords are wrong.");
                return null;
            }
            for(BankAccount user:Accounts){
                if(user.card_number==card_number&&passward.equals(user.passward)){
                    System.out.println("Login succeeded.");
                    return user;
                }
            }
        }
    }
}

class BankAccount{
    String username;
    String passward;
    int card_number;
    double balance;
    ArrayBlockingQueue<String> log=new ArrayBlockingQueue<>(6);
    
    public BankAccount(){}
    public BankAccount(int number,String name,String pwd){
        this.card_number=number;
        this.username=name;
        this.passward=pwd;
    }
    public void show_balance(){
        System.out.println("Your balance is "+balance);
    }
    public void change_name(String name){
        System.out.println("Your username has changed from ["+this.username+"] to ["+name+"]");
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
                    System.out.println("You don't have enough money.");
                    return false;
                }
                this.balance-=money;
                iter.balance+=money;
                this.logged("You had transfer "+money+" to the account["+iter.card_number+"], now your balance is "+this.balance);
                iter.logged("You have received a remittance "+money+"from account["+this.card_number+"] and now your balance is "+iter.balance);
                return true;
            }
        }                
        System.out.println("There is no such an Account whose card number is ["+card_number+"]");
        return false;
    }

    public void deposit(double money){
        try{
            CheckingAccount.check_negative_deposit(money);
        }catch(IllegalArgumentException e){
            System.out.println("Your deposited amount should be positive.");
            return;
        }
        this.balance+=money;
        System.out.println("Deposit succeeded.");
        logged("You had deposited "+money+" into your account, now your balance is "+balance);
    }
    public boolean withdraw(double money){
        try{
            CheckingAccount.check_overdrawn(this.balance, money);
        }catch(IllegalArgumentException e){
            System.out.println("You can't withdraw money which exteeds your balance.");
            return false;
        }
        this.balance-=money;
        System.out.println("Withdrawal succeeded.");
        logged("You had withdraw "+money+" from your account, now your balance is "+balance);
        return true;
    }
}


public class Test3 {
    public static void main(String[] args) {
        System.out.println("Welcome to use our Bank System.");
        System.out.println("Enter your instruction:");
        System.out.println("1 to register.");
        System.out.println("2 to login.");
        System.out.println("0 to exit.");
        while(true){
            BANK:
            System.out.println("[System]Please enter your instruction:");
            Scanner ins=new Scanner(System.in);
            try{
            int i=ins.nextInt();
            switch(i){
                case 0:System.exit(0);
                case 1:BankSystem.register();
                break;
                case 2:{
                    BankAccount myAccount=BankSystem.login();
                    if(myAccount==null)break;
                    System.out.println("Now submit your operation:");
                    System.out.println("1 to deposit.");
                    System.out.println("2 to withdraw.");
                    System.out.println("3 to transfer.");
                    System.out.println("4 to show your balance.");
                    System.out.println("5 to check access record.");
                    System.out.println("6 to change username.");
                    System.out.println("7 to log out.");
                    System.out.println("0 to exit.");
                    ACCOUNT:
                    while(true){
                        System.out.println("[Account]Please enter your instruction:");
                        try{
                            int j=ins.nextInt();
                            switch(j){
                                case 1:
                                System.out.print("How much money do you want to deposit: ");
                                double money_deposit=ins.nextDouble();
                                myAccount.deposit(money_deposit);
                                break;
                                case 2:
                                System.out.print("How much money do you want to withdraw: ");
                                double money_withdraw=ins.nextDouble();
                                myAccount.withdraw(money_withdraw);
                                break;
                                case 3:
                                System.out.println("Please input the account number which you want to transfer:");
                                int k=ins.nextInt();
                                System.out.print("How much money do you want to transfer: ");
                                double money_transfer=ins.nextDouble();
                                myAccount.transfer(k, money_transfer);
                                break;
                                case 4:
                                myAccount.show_balance();
                                break;
                                case 5:
                                System.out.println("Here are your access records:");
                                int count=1;
                                for(String l:myAccount.log){
                                    System.out.println(count+": "+l);
                                    count++;
                                }
                                break;
                                case 6:
                                System.out.println("Input new username you want to change: ");
                                myAccount.change_name(ins.next());
                                break;
                                case 7:
                                System.out.println("Your have logged out.");
                                break ACCOUNT;
                                case 0:
                                System.exit(0);
                                default:System.out.println("Your instruction is wrong.");
                                break;
                            }
                        }catch(InputMismatchException e){
                            System.out.println("Your instruction is wrong.");
                            ins=new Scanner(System.in);
                        }
                        
                    }
                }
            }
        }catch(Exception e){
            System.out.println("Your order is wrong.");
        }
    }
}
}
