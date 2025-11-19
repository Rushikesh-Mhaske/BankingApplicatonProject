package com.bankingapp.app.BankingApplication.repository;

import org.springframework.stereotype.Repository;

import com.bankingapp.app.BankingApplication.account.Account;

import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {

}
