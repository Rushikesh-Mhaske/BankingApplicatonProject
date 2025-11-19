package com.bankingapp.app.BankingApplication.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bankingapp.app.BankingApplication.AccountDto.AccountDto;
import com.bankingapp.app.BankingApplication.account.Account;
import com.bankingapp.app.BankingApplication.mapper.AccountMapper;
import com.bankingapp.app.BankingApplication.repository.AccountRepository;
import com.bankingapp.app.BankingApplication.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

	private AccountRepository accountRepository;
	

	public AccountServiceImpl(AccountRepository accountRepository) {
		super();
		this.accountRepository = accountRepository;
	}


	@Override
	public AccountDto createAccount(AccountDto accountDto) {
	
		Account account= AccountMapper.mapToAccount(accountDto);
	Account savedAccount=accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}


	@Override
	public AccountDto getAccountById(Long id) {
	
	Account account=accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
		return AccountMapper.mapToAccountDto(account);
	}


	@Override
	public AccountDto deposite(Long id, double amount) {
		Account account=accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
		
	double totalBalance=account.getBalance()+amount;
		account.setBalance(totalBalance);
	Account savedAccount=accountRepository.save(account);
	return AccountMapper.mapToAccountDto(savedAccount);
	}


	@Override
	public AccountDto withdraw(Long id, double amount) {
		Account account=accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
		if(account.getBalance()<amount) {
		
			throw new RuntimeException("Insufficient fund");
		}
	   double totalBalance=account.getBalance()-amount;
	   account.setBalance(totalBalance);
	   Account savedAccount=accountRepository.save(account);
	   
		return AccountMapper.mapToAccountDto(savedAccount);
	}


	@Override
	public List<AccountDto> getAllAccounts() {
	
	return accountRepository.findAll().stream().map((account)->AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());	
		
	}


	@Override
	public void deleteAccount(Long id) {
		
		Account account=accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
		accountRepository.delete(account);
	}

}
