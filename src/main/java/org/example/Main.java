package org.example;

import java.util.Scanner;

public class Main {
    static Scanner s = new Scanner(System.in);

    static void main() {

//        Account account1 = new Account("1", "Fadhel", 1000);
//        Account account2 = new Account("2", "Basil", 1000);
//        Account account3 = new Account("3", "Saud", 1000);
//        Account account4 = new Account("4", "Mohammed");
//        Account account5 = new Account("5", "Omar");

//        System.out.print("""
//                Choose which bank service you want to use:
//                1. deposit to account1
//                2. withdrawal from account2
//                3. transfer money from account1 to account3
//                """);
//        int choice = s.nextInt();
//
//        switch (choice){
//            case 1:
//                System.out.println("The account balance before: " + account1.getBalance());
//                System.out.println("The account owner name: " + account1.getName());
//                System.out.println("The account owner Id: " + account1.getId());
//                System.out.print("Enter amount to deposit: ");
//                int amount = s.nextInt();
//                account1.credit(amount);
//                System.out.println("Deposited successfully " + amount);
//                System.out.println("The account after: " + account1.toString());
//                break;
//            case 2:
//                System.out.println("The account before: " + account2.getBalance());
//                System.out.println("The account owner name: " + account2.getName());
//                System.out.println("The account owner Id: " + account2.getId());
//                System.out.print("Enter amount to withdraw: ");
//                int amount2 = s.nextInt();
//                account2.debit(amount2);
//                System.out.println("Debited successfully " + amount2);
//                System.out.println("The account after: " + account2.toString());
//                break;
//            case 3:
//                System.out.println("The account3 before: " + account3.getBalance());
//                System.out.println("The account3 owner name: " + account3.getName());
//                System.out.println("The account3 owner Id: " + account3.getId());
//                System.out.println("##############################");
//                System.out.println("The account1 before: " + account1.getBalance());
//                System.out.println("The account1 owner name: " + account1.getName());
//                System.out.println("The account1 owner Id: " + account1.getId());
//                System.out.print("Enter amount to transfer to account3: ");
//                int amount3 = s.nextInt();
//                account3.transferTo(account1, amount3);
//                System.out.println("Transfer successfully " + amount3);
//                System.out.println("The account3 after: " + account3.toString());
//                System.out.println("The account1 after: " + account1.toString());
//                break;
//
//            default:
//                System.out.println("Invalid choice");
//        }
//
//        System.out.println("\n#######################################\n");
//        System.out.println("account4 with default balance = 0: ");
//        System.out.println(account4.toString());
//        System.out.print("after deposit 500 SAR to account4 the balance is: ");
//        account4.setBalance(500);
//        System.out.println(account4.getBalance());
//        System.out.print("account4 after deposit another 500: ");
//        System.out.println(account4.credit(500));
//        System.out.println(account4.toString());
//        System.out.println("\n#######################################\n");
//        System.out.println("account5 with default balance = 0: ");
//        System.out.println(account5.toString());
//        System.out.print("after deposit 500 SAR to account5 the balance is: ");
//        account5.setBalance(500);
//        System.out.println(account5.getBalance());
//        System.out.print("account5 after deposit another 500: ");
//        System.out.println(account5.credit(500));
//        System.out.println(account5.toString());
//
//        System.out.println("""
//                \n######################################
//                ######################################
//                ######################################
//                """);
//
//        Employee employee1 = new Employee("1", "Fadhel", 500);
//        Employee employee2 = new Employee("2", "Basil", 500);
//        Employee employee3 = new Employee("3", "Saud", 500);
//        Employee employee4 = new Employee("4", "Mohammed", 500);
//        Employee employee5 = new Employee("5", "Omar", 500);
//
//        System.out.println("\nEmployee 1: ");
//        System.out.println("His name is " + employee1.getName());
//        System.out.println("His id is " + employee1.getId());
//        System.out.println("His salary is " + employee1.getSalary());
//        System.out.println("His annual salary is " + employee1.getAnnualSalary());
//        System.out.println("His salary after raise 10%: " + employee1.raisedSalary(10));
//        System.out.println("All employee 1 info: " +  employee1.toString());
//
//        System.out.println("\nEmployee 2: ");
//        System.out.println("His name is " + employee2.getName());
//        System.out.println("His id is " + employee2.getId());
//        System.out.println("His salary is " + employee2.getSalary());
//        System.out.println("His annual salary is " + employee2.getAnnualSalary());
//        System.out.println("His salary after raise 10%: " + employee2.raisedSalary(10));
//        System.out.println("All employee 2 info: " +  employee2.toString());
//
//        System.out.println("\nEmployee 3: ");
//        System.out.println("His name is " + employee3.getName());
//        System.out.println("His id is " + employee3.getId());
//        System.out.println("His salary is " + employee3.getSalary());
//        System.out.println("His annual salary is " + employee3.getAnnualSalary());
//        System.out.println("His salary after raise 10%: " + employee3.raisedSalary(10));
//        System.out.println("All employee 3 info: " +  employee3.toString());
//
//        System.out.println("\nEmployee 4: ");
//        System.out.println("His name is " + employee4.getName());
//        System.out.println("His id is " + employee4.getId());
//        System.out.println("His salary is " + employee4.getSalary());
//        System.out.println("His annual salary is " + employee4.getAnnualSalary());
//        System.out.println("His salary after raise 10%: " + employee4.raisedSalary(10));
//        System.out.println("All employee 4 info: " +  employee4.toString());
//
//        System.out.println("\nEmployee 5: ");
//        System.out.println("His name is " + employee5.getName());
//        System.out.println("His id is " + employee5.getId());
//        System.out.println("His salary is " + employee5.getSalary());
//        System.out.println("His annual salary is " + employee5.getAnnualSalary());
//        System.out.println("His salary after raise 10%: " + employee5.raisedSalary(10));
//        System.out.println("All employee 5 info: " +  employee5.toString());
    }
}
