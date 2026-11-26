package accounts.serialization;

import accounts.BankAccount;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public class BankAccountJsonSerializer implements BankAccountSerializer {

    @Inject
    BankAccountSerializeFactory bankAccountSerializeFactory;

    public String serializeAll(List<BankAccount> bankAccounts) {
        StringBuilder builder = new StringBuilder();

        builder.append("[");

        int i = 0;
        for (BankAccount bankAccount : bankAccounts) {
            builder.append(this.serialize(bankAccount));
            i ++;

            if (i != bankAccounts.size()) {
                builder.append(",");
            }
        }
        builder.append("]");

        return builder.toString();
    }

    public String serialize(BankAccount bankAccount) {
        BankAccountSerialize bankAccountSerialize =
                bankAccountSerializeFactory.createBankAccountSerialize(bankAccount);

        StringBuilder builder = new StringBuilder();

        builder.append("{");
        builder.append("\"accountNumber\": ");
        builder.append("\"" + bankAccountSerialize.accountNumber + "\"");
        builder.append("}");

        return builder.toString();
    }
}
