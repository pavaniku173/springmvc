package com.info.springmvc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.info.springmvc.model.Account;
import com.info.springmvc.service.AccountService;


@RestController
public class AccountController {
	
	@Autowired
	private AccountService service;
	//@RequestMapping(value="/saveAccount" ,method=RequestMethod.POST)
	@PostMapping("/insertAccount")
	 public String saveAccount(@RequestBody Account account) {
		try {
			//AccountWalletService service= new AccountWalletServiceImpl();
			account=service.saveAccount(account);
			}catch(Exception ex) {
			ex.printStackTrace();
		}
		 return account.toString();
		 
	 }
	
	@GetMapping("/findAll")
	public List<Account> getAllAccounts() {
		
		return service.getAllAccounts();
	
	}
	
	@GetMapping("/{Account_id}")
	public Account findById(@PathVariable("Account_id") String Account_id) {
		Account account= service.findById(Account_id);
		if(account==null) {
			throw new RuntimeException("account not found with id " + Account_id);
		}
		return account;
		
	}
	
	@DeleteMapping("/{id}")
	public void deleteAccount(@PathVariable("id") String id) {
	service.deleteAccount(id);
	}
	
	@PutMapping("/updateAccount")
	public Account updateAccount(@RequestBody Account account) {
		
		Account updatedaccount= service.updateAccount(account);
		if(updatedaccount==null) {
			throw new RuntimeException("account not found with id " + account.getId());
		}
		return updatedaccount;
		
		
	}

}
