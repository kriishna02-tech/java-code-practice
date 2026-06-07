class Bank{
        String name;
        double balance;

        Bank(String n ,double b){
            name=n;
            balance=b;
        }

        void showBalance(){
            System.out.println("Available balance is : " + balance);
        }
        double deposit(double x){
            balance= balance+x;
            return balance;
        }

        double withdraw(double x){
            balance= balance-x;
            return balance;
        }


}

class bankx{
    public static void main(String[] a){
        Bank b = new Bank("Krishna kumar", 999.0);
        b.showBalance();
        b.withdraw(500);
        b.showBalance();
        b.deposit(1000);
        b.showBalance();
    }
}