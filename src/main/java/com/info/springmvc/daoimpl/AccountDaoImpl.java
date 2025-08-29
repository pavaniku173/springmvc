package com.info.springmvc.daoimpl;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.info.springmvc.dao.AccountDao;
import com.info.springmvc.model.Account;

@Repository
public class AccountDaoImpl implements AccountDao{
	
	@Autowired
	private MongoTemplate template;
	
	@Override
	public Account saveAccount(Account account) {

		System.out.println("account details added successfully");
		return template.save(account);
	}

    @Override
	public List<Account> getAllAccounts() {
		System.out.println("fetching all the users");
		return template.findAll(Account.class);
	}
    
    @Override
	public Account findById(String Account_id) {
    	try {
    		ObjectId objId = new ObjectId(Account_id);
        	Query query= new Query();
        	query.addCriteria(Criteria.where("_id").is(objId));
    		System.out.println("fetching only one account based on id" + objId);
    		return template.findOne(query,Account.class);
    		
    	}catch(IllegalArgumentException ex) {
    		System.err.println("invalid objid" + Account_id);
    		
    		return null;
    	} 	
	}

	@Override
	public void deleteAccount(String id) {
		try {
    		ObjectId objId = new ObjectId(id);
        	Query query= new Query();
        	query.addCriteria(Criteria.where("_id").is(objId));
    		 template.remove(query,Account.class);
     		System.out.println("account deleted with id  " + objId);

    		
    	}catch(IllegalArgumentException ex) {
    		System.err.println("invalid objid to delete " + id);
    		
    	} 	
	}

	@Override
	public Account updateAccount(Account account) {
		System.out.println("updated account for id "+ account.getId());
		return template.save(account);
	}
}
