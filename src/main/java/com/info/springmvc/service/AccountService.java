package com.info.springmvc.service;

import java.util.List;

import com.info.springmvc.model.Account;

public interface AccountService {

	Account saveAccount(Account account);

	List<Account> getAllAccounts();

	Account findById(String Account_id);

	void deleteAccount(String id);

	Account updateAccount(Account account);


}
