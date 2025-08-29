package com.info.springmvc.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.info.springmvc.dao.AccountDao;
import com.info.springmvc.daoimpl.AccountDaoImpl;
import com.info.springmvc.model.Account;
import com.info.springmvc.service.AccountService;

@Service
@Component
public class AccountServiceImpl  implements AccountService{

	@Autowired
	private AccountDao dao;
	@Override
	public Account saveAccount(Account account) {
		
		try {
			//AccountWalletDao dao= new AccountWalletDaoImpl();
			account=dao.saveAccount(account);
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return account;
		
	}
	@Override
	public List<Account> getAllAccounts() {
		return dao.getAllAccounts();
	}
	
	@Override
	public Account findById(String Account_id) {
		return dao.findById(Account_id);
	}
	
	@Override
	public void deleteAccount(String id) {
		 dao.deleteAccount(id);
	}
	@Override
	public Account updateAccount(Account account) {
		Account existingaccount= dao.findById(account.getId().toHexString());
		if(existingaccount!=null) {
			return dao.updateAccount(account);
         }else 
        	 return null;
	}

}
