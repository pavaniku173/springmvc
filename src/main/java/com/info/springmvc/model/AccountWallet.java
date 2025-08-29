package com.info.springmvc.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


public class AccountWallet implements Serializable{

	private static final long serialVersionUID = 1L;
	private String Aw_id;
	private String walletName;
	private BigDecimal walletAmount;
	private Date createDate;
	private Date transactionDate;
	private Date updatedDate;
	private Account account;
	
	
	public String getAw_id() {
		return Aw_id;
	}
	public void setAw_id(String aw_id) {
		Aw_id = aw_id;
	}
	public String getWalletName() {
		return walletName;
	}
	public void setWalletName(String walletName) {
		this.walletName = walletName;
	}
	public BigDecimal getWalletAmount() {
		return walletAmount;
	}
	public void setWalletAmount(BigDecimal walletAmount) {
		this.walletAmount = walletAmount;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public Date getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		this.account = account;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	

}
