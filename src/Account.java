import java.util.Scanner;

public class Account
{
    String holder, num, mail, mobile, date;
    double balance;
    String pin;
    String transaction[] = new String[100];
    int transCount = 0;
   static String country=" INDIA";


    static void showContry()
    {
        System.out.println("Country  :"+country);
    }
    void addAccount(Scanner sc) {
        boolean t = true;
        while (t) {
            System.out.println("Enter account holder Full name :");
            System.out.print("caste :");
            String caste = sc.nextLine().trim();
            System.out.print("name :");
            String name = sc.nextLine().trim();
            System.out.print("Father name :");
            String fn = sc.nextLine().trim();
            if (caste.isEmpty() || name.isEmpty() || fn.isEmpty()) {
                System.out.println("Eneter valid full name ");
                t = true;
            } else {
                this.holder = caste + " " + name + " " + fn;
                t = false;
                break;
            }
        }
        boolean k = false;
        while (!k) {

            System.out.println("Enter account number :");
            String B = sc.nextLine();
            if (B.length() >= 10 && B.length() <= 14) {
                this.num = B;
                k = true;
                break;
            }
            if (k != true) {
                System.out.println("Inavlid account number format enter again!");
            }
        }
        while (true) {
            System.out.println("Enter bank balance :");
            double bal = sc.nextDouble();
            if (bal < 500) {
                System.out.println("minemum balance shoud be 500 $");
            } else {
                this.balance = bal;
                break;
            }
        }
        sc.nextLine();
        while (true) {
            System.out.println("Eneter email ID :");
            String ml = sc.nextLine();
            if (ml.contains("@gmail.com")) {
                this.mail = ml;
                break;
            } else {
                System.out.println("Invalid email format");
            }
        }
        boolean pt = true;
        while (pt) {
            System.out.println("Enter mobile number :");
            String s = sc.nextLine();
            if (s.length() == 10) {
                pt = false;
                this.mobile = s;
                break;
            }
            if (pt != false) {
                System.out.println("Mobile number must be 10 digits !");
            }
        }
        System.out.println("Enetr opening date :");
        this.date = sc.nextLine();

        boolean reksha = false;
        while (!reksha) {
            System.out.println("Enetr account PIN :");
            String v = sc.nextLine();
            if (v.length() == 4) {
                this.pin = v;
                reksha = true;
                break;
            }
            if (reksha != true) {
                System.out.println("PIN must be 4 Digit !");
            }
        }
    }

    public double getBalance() {
        return balance;
    }

    void checkBankBalance(Account a[], Scanner sc) {
        System.out.println("Eneter PIN number to check balance :");
        String nc = sc.nextLine();
        boolean chek = false;
        for (int i = 0; i < a.length; i++) {

            if (a[i].pin.equals(nc)) {
                chek = true;
                System.out.println("Bank balance =" + a[i].balance);
            }
        }
        if (chek != true) {
            System.out.println("Inavlid PIN or Account not found !");
        }
    }

    void getWithDrew(Account a[], Scanner sc) {
        System.out.println("Enter PIN number to get with drew :");
        String nc = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < a.length; i++) {

            if (a[i].pin.equals(nc)) {
                found = true;
                System.out.println("Enter ammount that you want to with drew frome this account :");
                double d = sc.nextDouble();
                if (d <= a[i].balance) {
                    a[i].balance = a[i].balance - d;
                    a[i].transaction[a[i].transCount] = "Withdraw: " + d + " Date :" + java.time.LocalDate.now();
                    a[i].transCount++;
                    System.out.println(d + " ammount with drewd from account !!");
                    System.out.println("Your new balance =" + a[i].balance);
                    break;
                } else {
                    System.out.println("-- ----  B I G  A m m o u n t   !  ------");
                }
            }
        }
        if (found != true) {
            System.out.println("Invalid PIN  !");
        }
    }

    void giveDeposite(Account x[], Scanner sc) {
        System.out.println("Enter account number to give diposite :");
        String nc = sc.nextLine();
        boolean ohh = false;
        for (int i = 0; i < x.length; i++) {
            if (x[i].num.equals(nc)) {
                ohh = true;
                System.out.println("Enter deposite Ammount :");
                double r = sc.nextDouble();
                sc.nextLine();
                x[i].balance = x[i].balance + r;
                x[i].transaction[x[i].transCount] = " Deposited: " + r + " date :- " + java.time.LocalDate.now();
                x[i].transCount++;
                System.out.println(r + " $ Succesfully diposited !");
                System.out.println("Old ammount =" + (x[i].balance - r));
                System.out.println("New Ammount after dipostite = " + x[i].balance);
            }
        }
        if (ohh != true) {
            System.out.println("Inavlid account number !");
        }
    }

    void displayAccountDetails(Account c[]) {
        for (int i = 0; i < c.length; i++) {
            System.out.println("--------------------------------------------------------- ACCOUNT " + (i + 1) + " ---------------------------------------------------------------------");
            Account.showContry();
            System.out.println("HOLDER NAME :" + c[i].holder.toUpperCase());
            System.out.println("ACCOUNT NUMBER :" + c[i].num.toUpperCase());
            System.out.println("HOLDER E-MAIL :" + c[i].mail);
            System.out.println("MOBILE NUMBER :" + "+91 " + c[i].mobile + ".");
            System.out.println("TOTAL BALANCE :" + c[i].balance + " $");

            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    void showTransactions() {
        System.out.println("* Transaction History :");
        for (int i = 0; i < transCount; i++) {
            System.out.println(transaction[i]);
        }
    }

    void search(Account ac[], Scanner sc) {
        boolean fouund = false;
        System.out.print("Enter Account numeber that you search() :");
        String x = sc.nextLine();
        for (int i = 0; i < ac.length; i++) {
            if (ac[i].num.equals(x)) {
                System.out.println("Account " + (i + 1) + " details :");
                System.out.println("HOLDER NAME :" + ac[i].holder.toUpperCase());
                System.out.println("ACCOUNT NUMBER :" + ac[i].num);
                System.out.println("HOLDER E-MAIL :" + ac[i].mail);
                System.out.println("MOBILE NUMBER :" + ac[i].mobile);
                System.out.println("TOTAL BALANCE :" + ac[i].balance);
                System.out.println("---------------------------------------------------------");
                fouund = true;
                break;
            }
        }
        if (fouund == false) {
            System.out.println("Account not fouund !");
        }
    }

    void getHigh(Account a[]) {
        double max = a[0].getBalance();
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i].balance > max) {
                index = i;
            }
        }
        System.out.println("HOLDER NAME :" + a[index].holder.toUpperCase());
        System.out.println("ACCOUNT NUMBER :" + a[index].num);
        System.out.println("HOLDER E-MAIL :" + a[index].mail);
        System.out.println("MOBILE NUMBER :" + a[index].mobile);
        System.out.println("TOTAL BALANCE :" + a[index].balance);
        System.out.println("---------------------------------------------------------");
    }

    public void updateMail(Account a[], Scanner sc) {
        System.out.println("Enter account PIN to update email ID :");
        String okay = sc.nextLine();
        boolean xx = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i].pin.equals(okay)) {
                xx = true;
                System.out.println("Enter new email ID :");
                a[i].mail = sc.nextLine();
                System.out.println("Email id succesfulyy updated !");
                break;
            }
        }
        if (xx != true) {
            System.out.println("Acccount not found !");
        }
    }

    public void updateMoibile(Account b[], Scanner sc) {
        System.out.println("Enter account PIN to update mobile number  :");
        String okay = sc.nextLine();
        boolean xx = false;
        for (int i = 0; i < b.length; i++) {
            if (b[i].pin.equals(okay)) {
                xx = true;
                System.out.println("Enter new mobile number  :");
                b[i].mobile = sc.nextLine();
                System.out.println("mobile numeber succesfulyy updated !");
                break;
            }
        }
        if (xx != true) {
            System.out.println("Acccount not found !");
        }

    }

    public void updatePin(Account p[], Scanner sc) {
        System.out.println("Enter account PIN to update PIN  :");
        String okay = sc.nextLine();
        boolean xx = false;
        for (int i = 0; i < p.length; i++) {
            if (p[i].pin.equals(okay)) {
                xx = true;
                System.out.println("Enter new PIN :");
                p[i].pin = sc.nextLine();
                System.out.println("PIN number  succesfulyy updated !");
                break;
            }
        }
        if (xx != true) {
            System.out.println("Acccount not found !");
        }
    }

    void updateName(Account n[], Scanner sc) {
        System.out.println("Enter account PIN to update holder name :");
        String okay = sc.nextLine();
        boolean xx = false;
        for (int i = 0; i < n.length; i++) {
            if (n[i].pin.equals(okay)) {
                xx = true;
                System.out.println("Enter new Holder name :");
                n[i].holder = sc.nextLine();
                System.out.println("name succesfulyy updated !");
                break;
            }
        }
        if (xx != true) {
            System.out.println("Acccount not found !");
        }
    }
}

class Transcation {
    String type;
    double amount;
    String date;

    Transcation(String type, double amount, String date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    void showTransaction() {
        System.out.println(type + " Amount: " + amount + " Date: " + date);
    }

}

class MainAccount
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("========================================================================================================================================================================");
        System.out.println("==============================================================|    B A N K - M A N A G E M E N T -S Y S T E M    |===========================================================");
        System.out.println("========================================================================================================================================================================");
        System.out.print("ENTER USERNAME  :");
        String name = sc.nextLine();
        String defalultPassword = "Dhruv@777";
        boolean flag = true;
        boolean loced = false;
        int countlogin = 0;
        while (flag) {
            System.out.print("Enter password to Login into System :");
            String password = sc.nextLine();
            if (password.equals(defalultPassword)) {
                System.out.println(" Your password is correct! you are succesfulyy login in this System ");
                flag = false;
                break;
            }
            if (flag != false) {
                countlogin++;
                if (countlogin > 3) {
                    System.out.println(name + " Your account is locked for 5 days becuse you fill wrong password more than 3 times ");
                    loced = true;
                    break;
                } else {
                    System.out.println("Invalid password re enter please !");
                }
            }
        }
        if (loced == false)
        {
            Account ac[] = null;
            int choice;
            do {
                System.out.println("*================================= SYSTEM MENU =====================================*");
                System.out.println("1.Create new account :");
                System.out.println("2.Check bank balance : ");
                System.out.println("3.with drew frome bank balance :");
                System.out.println("4.diposite bank balance : ");
                System.out.println("5.display all accounts Details : :");
                System.out.println("6.search account by Account number :");
                System.out.println("7.search High Ammount acccount :");
                System.out.println("8.Check Transactions :");
                System.out.println("9.Upadte account details : ");
                System.out.println("10.Exit from system  :");
                System.out.print("Enter choice -->");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter number of accounts that you want to create :");
                        int n = sc.nextInt();
                        sc.nextLine();
                        ac = new Account[n];
                        for (int i = 0; i < ac.length; i++) {
                            System.out.println("Enter " + (i + 1) + " account details :");
                            ac[i] = new Account();
                            ac[i].addAccount(sc);
                        }
                        System.out.println("----------------" + (n) + " ACCOUNTS CREATED ------------------");
                        break;
                    case 8:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        System.out.println("_________ All ACCOUNT TRANSACTION HISTORY _____________");
                        for (int i = 0; i < ac.length; i++) {
                            ac[i].showTransactions();
                        }
                        break;
                    case 2:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        ac[0].checkBankBalance(ac, sc);
                        break;
                    case 3:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        ac[0].getWithDrew(ac, sc);
                        break;
                    case 4:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        ac[0].giveDeposite(ac, sc);
                        break;
                    case 5:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        ac[0].displayAccountDetails(ac);
                        break;
                    case 6:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        ac[0].search(ac, sc);
                        break;
                    case 7:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                        ac[0].getHigh(ac);
                        break;
                    case 9:
                        if (ac == null && choice != 1 && choice != 8) {
                            System.out.println("Please create account first !");
                            continue;
                        }
                    {
                        int wish;

                        do {
                            System.out.println("1.update Mail ID :");
                            System.out.println("2.update mobile numeber :");
                            System.out.println("3.update account PIN  :");
                            System.out.println("4.Update name :");
                            System.out.println("5.exit update menu :");
                            wish = sc.nextInt();
                            sc.nextLine();
                            switch (wish) {
                                case 1:
                                    ac[0].updateMail(ac, sc);
                                    break;
                                case 2:
                                    ac[0].updateMoibile(ac, sc);
                                    break;
                                case 3:
                                    ac[0].updatePin(ac, sc);
                                    break;
                                case 4:
                                    ac[0].updateName(ac, sc);
                                    break;
                                case 5:
                                    System.out.println("Given value updated !!!");
                                    break;
                            }
                        }
                        while (wish != 5);
                    }
                    break;
                    case 10:
                        System.out.println("-----------------------------------------E X I T-----------------------------------------------");
                        break;
                    default:
                        System.out.println("Enter valid choice !!");
                }
            }
            while (choice != 10);
        }
        else
        {
            System.exit(0);
        }
    }
}

