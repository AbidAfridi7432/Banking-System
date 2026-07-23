package com.abid.BankingSystem.Service;

import com.abid.BankingSystem.Entity.Account;
import com.abid.BankingSystem.Enum.AccountStatus;
import com.abid.BankingSystem.Repoistory.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepo accountRepo;


    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }

    public Account getAccountsById(@PathVariable long id) {
        return accountRepo.findById(id).orElse(null);
    }


    public Account createAccount(@RequestBody Account account) {
        return accountRepo.save(account);
    }



    public Account updateAccount(Long id, Account updatedAccount) {
        Account account = accountRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setAccountHolderName(updatedAccount.getAccountHolderName());
        account.setBalance(updatedAccount.getBalance());
        account.setAccountType(updatedAccount.getAccountType());
        account.setBranchName(updatedAccount.getBranchName());
        account.setStatus(updatedAccount.getStatus());

        // Change account number only if it is unique
        account.setAccountNumber(updatedAccount.getAccountNumber());

        return accountRepo.save(account);
    }


    public void deleteById(long id) {
         accountRepo.deleteById(id);
    }


    public Account closeAccountById(long id) {
        Account account = accountRepo.findById(id).orElseThrow(()->
                new RuntimeException("Account not found"));

        account.setStatus(AccountStatus.CLOSED);
        return accountRepo.save(account);
    }

    public Account freezeAccountById(long id) {
        Account account = accountRepo.findById(id).orElseThrow(()->
                new RuntimeException("Account not found"));

        account.setStatus(AccountStatus.FROZEN);
        return accountRepo.save(account);
    }


    public Account activateAccountById(long id) {
        Account account = accountRepo.findById(id).orElseThrow(()->
                new RuntimeException("Account Not Found"));

        account.setStatus(AccountStatus.ACTIVE);
        return accountRepo.save(account);
    }
}
