import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        double[] accountBalance = new double[1000];
        String[] accountName = new String[1000];
        int option , size = 100;
        while (true){
            System.out.println("Welcome to Codingal Banking Services");
            System.out.println("Banking Menu:");
            System.out.println("Select any one option ");
            System.out.println("1-> Add Customer");
            System.out.println("2-> Change Customer Name");
            System.out.println("3-> Check Account Balance");
            System.out.println("4-> Update Account Balance");
            System.out.println("5-> Summary of All Accounts");
            System.out.println("6-> Quit");

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your option to proceed ahead:");

            option = sc.nextInt();
            if (option == 1){
                System.out.println("\nAdd Customer \nMenu");

                sc.nextLine();
                System.out.println("\nEnter Customer Name:");
                String name = sc.nextLine();
                accountName[size] = name;
                System.out.println("Enter Opening Balace Amount:");
                double amt = sc.nextDouble();
                accountBalance[size] = amt;

                System.out.println("Account created Successfully. \n");
                System.out.println("Account Details: \n");
                System.out.println("Account Number:" +(size));
                System.out.println("Account Name:" + accountName[size]);
                System.out.println("Account Balance:" + accountBalance[size] + "Rs \n");
                System.out.println("============================");

                size = size+1 ;

            }
            else if(option ==2){
                System.out.println("\n Change Customer Name Menu");
                System.out.println("\n Enter your account number:");

                int accountIndex;
                String temp;

                accountIndex = sc.nextInt();
                sc.nextLine();
                if(accountIndex > size){
                    System.out.println("Account doesnot exist.");
                    System.out.println("Terminating...");
                }else {
                    temp = accountName[accountIndex];
                    System.out.println("Enter the new name:");
                    String name = sc.nextLine();
                    accountName[accountIndex]= name;
                    System.out.println("Name is succefully updated from"+ temp + "to" + name + "\n");

                }
                System.out.println("=======================");
                } else if(option == 3){
                    System.out.println("\nCheck Account Balance");
                    System.out.println("\n Enter your Account Number:");
                    int accountIndex;
                    accountIndex = sc.nextInt();
                    if (accountIndex > size){
                        System.out.println("Account does not exist.");
                        System.out.println("Terminating...");
                    }else{
                        System.out.println(accountName[accountIndex]+" your balance is"+ accountBalance[accountIndex] +"rs.");
                    }
                }
            }
        }
    } 
