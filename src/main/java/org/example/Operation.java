package org.example;

import java.util.Scanner;

public class Operation {
    public static void bankinfo() {
        Scanner scan = new Scanner(System.in);
        System.out.println(" ----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" ***Banking System Application***");
        System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(" 1. Create a new account  \n 2. Check Balance\n 3. Deposit the amount \n 4. Withdraw the amount  \n 5. Watch demo account \n 6. Delete Account \n 7. Display All Accounts \n 8. Exit  \n\nENTER YOUR CHOICE :: ");
        int key = scan.nextInt();
        operation(key);
    }

    public static void operation(int key) {
        Scanner scan = new Scanner(System.in);
        Process bankProcess = new Process();
        switch (key) {
            case 1:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                bankProcess.openAccount();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 2:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                bankProcess.checkBalance();
                System.out.println();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 3:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                System.out.println("---------WELCOME TO DEPOSIT PAGE---------------- ");
                bankProcess.deposit();
                System.out.println();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 4:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                bankProcess.withdraw();
                System.out.println();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 5:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                bankProcess.demoAccount();
                System.out.println();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 6:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                bankProcess.deleteAccount();
                System.out.println();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 7:
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                bankProcess.displayAllAccounts();
                System.out.println();
                System.out.println(" -----------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("MAIN PAGE_:: PRESS 1 ::");
                if (scan.nextInt() == 1)
                    bankinfo();
                break;
            case 8:
                System.out.println("THANKS FOR USING OUR BANK APPLICATION");
                break;
        }
    }
}
