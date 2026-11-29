import transaction.Account;
import reports.TransactionReport;
public class MainProgram4 {
public static void main(String[] args) {
Account account = new Account(1001, 5000);
account.deposit(2000);
account.withdraw(1500);
TransactionReport report = new TransactionReport();
report.generateReport(account);
System.out.println("M Anurag"+ "1WN25CS125");
}}