package com.banking.bankingapp.service;

import com.banking.bankingapp.dto.AccountDto;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);
}
