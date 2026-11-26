package person.services;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import person.AccountOwner;
import person.factories.AccountOwnerFactory;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@Singleton
public class AccountOwnerService {

    List<AccountOwner> accountOwners = new LinkedList<>();

    @Inject
    AccountOwnerFactory accountOwnerFactory;

    public AccountOwner createAccountOwner(String name, String lastName)
    {
        AccountOwner owner = accountOwnerFactory.createAccountOwner(name, lastName);
        owner.setUuid(UUID.randomUUID().toString());

        accountOwners.add(owner);

        return owner;
    }

}
