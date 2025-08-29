package com.info.springmvc.dao;

import java.util.List;

import com.info.springmvc.model.Account;

public interface AccountDao {

	Account saveAccount(Account account);

	List<Account> getAllAccounts();

	Account findById(String Account_id);
	
    void deleteAccount(String id);

	Account updateAccount(Account account);

}
