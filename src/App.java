import accounts.BankAccount;
import accounts.InterestPoint;
import accounts.StudentAccount;
import accounts.serialization.BankAccountSerializer;
import accounts.services.IBankAccountService;
import com.google.inject.Inject;
import notifier.NotifierService;
import person.AccountOwner;
import person.services.AccountOwnerService;
import transfer.DepositTransferService;
import transfer.WithdrawTransferService;


public class App {

    @Inject
    private AccountOwnerService accountOwnerService;

    @Inject
    private NotifierService notifierService;

    @Inject
    private IBankAccountService bankAccountService;

    @Inject
    private BankAccountSerializer bankAccountXmlSerializer;

    @Inject
    private BankAccountSerializer bankAccountJsonSerializer;

    @Inject
    private DepositTransferService depositTransferService;

    @Inject
    private WithdrawTransferService withdrawTransferService;

    public void run() {

        AccountOwner accountOwner = this.accountOwnerService.createAccountOwner("Tomas", "Pesek");

        /*

        IBankAccountService bankAccountWithLoggerService
                = container.bankAccountWithLoggerService;
        IBankAccountService bankAccountWithTimeLoggerService
                = container.bankAccountWithTimeLoggerService;
        IBankAccountService bankAccountWithLoggerAndTimeLoggerService
                = container.bankAccountWithLoggerAndTimeLoggerService;
        */

        System.out.println("ORIGINAL");
        BankAccount bankAccount = bankAccountService.createCurrentBankAccount(accountOwner, 500);
        System.out.println("========");

        System.out.println("WITH LOGGER");
        BankAccount studentAccount = bankAccountService.createStudentBankAccount(accountOwner, 500, "Delta");
        System.out.println("========");

        System.out.println("WITH TIME LOGGER");
        BankAccount savingAccount = bankAccountService.createSavingBankAccount(accountOwner, 500);
        System.out.println("========");

        System.out.println("WITH LOGGER AND TIME LOGGER");
        BankAccount businessAccount = bankAccountService.createBusinessBankAccount(accountOwner, 500);
        System.out.println("========");

        String bankAccountXml = this.bankAccountXmlSerializer.serialize(bankAccount);
        String bankAccountXmlAll = this.bankAccountXmlSerializer.serializeAll(bankAccountService.getBankAccounts());

        String bankAccountJson = this.bankAccountJsonSerializer.serialize(bankAccount);
        String bankAccountJsonAll = this.bankAccountJsonSerializer.serializeAll(bankAccountService.getBankAccounts());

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

        this.depositTransferService.deposit(bankAccount, 400);
        this.depositTransferService.deposit(bankAccount, 100);
        this.depositTransferService.deposit(bankAccount, 200);
        this.depositTransferService.deposit(bankAccount, 600);

        printBalance(bankAccount);

        this.withdrawTransferService.withdraw(bankAccount, 300);
        this.withdrawTransferService.withdraw(bankAccount, 300);

        this.withdrawTransferService.withdraw(bankAccount, 100);
        this.withdrawTransferService.withdraw(bankAccount, 50);
        this.withdrawTransferService.withdraw(bankAccount, 400);

        printBalance(bankAccount);
    }

    private static void printBalance(BankAccount bankAccount) {
        System.out.println("balance: " + bankAccount.getBalance());
    }

}
