import accounts.*;
import accounts.serialization.BankAccountGsonSerializer;
import accounts.serialization.BankAccountJsonSerializer;
import accounts.serialization.BankAccountSerializer;
import accounts.serialization.BankAccountXmlSerializer;
import accounts.services.BankAccountService;
import accounts.services.IBankAccountService;
import accounts.services.decorators.BankAccountWithLoggerService;
import accounts.services.decorators.BankAccountWithLoggerWithTimeService;
import person.AccountOwner;
import person.factories.AccountOwnerFactory;
import person.services.AccountOwnerService;
import transfer.DepositTransferService;
import transfer.WithdrawTransferService;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        AccountOwnerService accountOwnerService = new AccountOwnerService();

        IBankAccountService bankAccountService
                = new BankAccountService();
        IBankAccountService bankAccountWithLoggerService
                = new BankAccountWithLoggerService(bankAccountService);
        IBankAccountService bankAccountWithTimeLoggerService
                = new BankAccountWithLoggerWithTimeService(bankAccountService);
        IBankAccountService bankAccountWithLoggerAndTimeLoggerService
                = new BankAccountWithLoggerService(bankAccountWithTimeLoggerService);

        AccountOwner accountOwner = accountOwnerService.createAccountOwner("Tomas", "Pesek");

        System.out.println("ORIGINAL");
        BankAccount bankAccount = bankAccountService.createCurrentBankAccount(accountOwner, 500);
        System.out.println("========");

        System.out.println("WITH LOGGER");
        BankAccount studentAccount = bankAccountWithLoggerService.createStudentBankAccount(accountOwner, 500, "Delta");
        System.out.println("========");

        System.out.println("WITH TIME LOGGER");
        BankAccount savingAccount = bankAccountWithTimeLoggerService.createSavingBankAccount(accountOwner, 500);
        System.out.println("========");

        System.out.println("WITH LOGGER AND TIME LOGGER");
        BankAccount businessAccount = bankAccountWithLoggerAndTimeLoggerService.createBusinessBankAccount(accountOwner, 500);
        System.out.println("========");

        BankAccountSerializer bankAccountJsonSerializer = new BankAccountGsonSerializer();
        BankAccountSerializer bankAccountXmlSerializer = new BankAccountXmlSerializer();

        String bankAccountXml = bankAccountXmlSerializer.serialize(bankAccount);
        String bankAccountXmlAll = bankAccountXmlSerializer.serializeAll(bankAccountService.getBankAccounts());

        String bankAccountJson = bankAccountJsonSerializer.serialize(bankAccount);
        String bankAccountJsonAll = bankAccountJsonSerializer.serializeAll(bankAccountService.getBankAccounts());

        System.out.println(bankAccountXml);
        System.out.println(bankAccountXmlAll);

        System.out.println(bankAccountJson);
        System.out.println(bankAccountJsonAll);


        for (BankAccount account: bankAccountService.getBankAccounts()){
            if (account instanceof InterestPoint) {
                ((InterestPoint)account).calculateInterest();
            }
        }

        for (BankAccount account: bankAccountService.getBankAccounts()){

            if (account instanceof StudentAccount) {
                StudentAccount stdAccount = (StudentAccount) account;
                System.out.println("school: " + stdAccount.getSchoolName());
            }

            System.out.println("balance: " + account.getBalance());

        }

        printBalance(bankAccount);

        DepositTransferService depositTransferService = new DepositTransferService();
        depositTransferService.deposit(bankAccount, 400);
        depositTransferService.deposit(bankAccount, 100);
        depositTransferService.deposit(bankAccount, 200);
        depositTransferService.deposit(bankAccount, 600);

        printBalance(bankAccount);

        WithdrawTransferService withdrawTransferService = new WithdrawTransferService();

        withdrawTransferService.withdraw(bankAccount, 300);
        withdrawTransferService.withdraw(bankAccount, 300);

        withdrawTransferService.withdraw(bankAccount, 100);
        withdrawTransferService.withdraw(bankAccount, 50);
        withdrawTransferService.withdraw(bankAccount, 400);

        printBalance(bankAccount);

    }

    private static void printBalance(BankAccount bankAccount) {
        System.out.println("balance: " + bankAccount.getBalance());
    }
}