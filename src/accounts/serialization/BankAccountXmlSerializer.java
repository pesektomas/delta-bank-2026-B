package accounts.serialization;

import accounts.BankAccount;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public class BankAccountXmlSerializer implements BankAccountSerializer {

    @Inject
    BankAccountSerializeFactory bankAccountSerializeFactory;

    public String serializeAll(List<BankAccount> bankAccounts) {
        StringBuilder builder = new StringBuilder();

        builder.append("<root>");
        for (BankAccount bankAccount : bankAccounts) {
            builder.append(this.serialize(bankAccount));
        }
        builder.append("</root>");

        return builder.toString();
    }

    public String serialize(BankAccount bankAccount) {
        BankAccountSerialize bankAccountSerialize =
                bankAccountSerializeFactory.createBankAccountSerialize(bankAccount);

        StringBuilder builder = new StringBuilder();

        builder.append("<bankAccountNumber>");
        builder.append(bankAccountSerialize.accountNumber);
        builder.append("</bankAccountNumber>");

        return builder.toString();
    }

}
