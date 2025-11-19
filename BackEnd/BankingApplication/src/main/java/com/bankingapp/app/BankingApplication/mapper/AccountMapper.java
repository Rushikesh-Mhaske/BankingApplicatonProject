package com.bankingapp.app.BankingApplication.mapper;

import com.bankingapp.app.BankingApplication.AccountDto.AccountDto;
import com.bankingapp.app.BankingApplication.account.Account;

public class AccountMapper {

	
	public static Account mapToAccount(AccountDto accountDto)
	{
		Account account=new Account(
				accountDto.getId(),
				accountDto.getAccountHolderName(),
				accountDto.getBalance()
				
				);
				return account;
	}
	
	public static AccountDto mapToAccountDto(Account account)
	{
		AccountDto accountDto=new AccountDto(
				
				account.getId(),
				account.getAccountHolderName(),
				account.getBalance()
				
				);
		return accountDto;
	}
}
