package com.ruvent.riocampobank.account.services;

import com.ruvent.riocampobank.account.dtos.AccountDTO;
import com.ruvent.riocampobank.account.entity.Account;
import com.ruvent.riocampobank.auth_users.entity.User;
import com.ruvent.riocampobank.enums.AccountType;
import com.ruvent.riocampobank.res.Response;

import java.util.List;

public interface AccountService {
    Account createAccount(AccountType accountType, User user);

    Response<List<AccountDTO>> getMyAccounts();

    Response<?> closeAccount(String accountNumber);
}
