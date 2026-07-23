package com.abid.BankingSystem.Service;

import com.abid.BankingSystem.Entity.Account;
import com.abid.BankingSystem.Entity.Transaction;
import com.abid.BankingSystem.Enum.TransactionType;
import com.abid.BankingSystem.Repoistory.AccountRepo;
import com.abid.BankingSystem.Repoistory.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;




@Service
public class TransactionService {

    @Autowired
    private TransactionRepo transactionRepo;
    @Autowired
    private AccountRepo accountRepo;

    public List<Transaction> getAllTransaction() {
        return transactionRepo.findAll();
    }


    public Transaction deposit(Long accountId, Double amount, String description) {

        Account account = accountRepo.findById(accountId).orElseThrow(()-> new RuntimeException("Account Not Found"));
        account.setBalance(account.getBalance() + amount);
        accountRepo.save(account);

        Transaction transaction = Transaction.builder()
                .amount(amount)
                .transactionType(TransactionType.DEPOSIT)
                .transactionDate(LocalDateTime.now())
                .description(description)
                .fromAccount(account)
                .build();

        return transactionRepo.save(transaction);
    }



    public Transaction withdraw(Long accountId, Double amount, String description) {
        Account account = accountRepo.findById(accountId).orElseThrow(()-> new RuntimeException("Account Not Found"));
        account.setBalance(account.getBalance() -amount);
        accountRepo.save(account);

        Transaction transaction = Transaction.builder()
                        .amount(amount)
                                .transactionType(TransactionType.WITHDRAW)
                                        .transactionDate(LocalDateTime.now())
                                                .description(description)
                                                        .fromAccount(account)
                                                                .build();
        return transactionRepo.save(transaction);
    }


    public Transaction transfer(Long fromaccountId,Long toaccountId, Double ammount, String description) {
        Account fromaccount = accountRepo.findById(fromaccountId).orElseThrow(()-> new RuntimeException("Sender Account Not Found"));
        Account toaccount = accountRepo.findById(toaccountId).orElseThrow(()-> new RuntimeException("Reciver AccountNot Found"));

        if (fromaccount.getBalance() < ammount){
            throw new RuntimeException("Insufficient Balance");
        }

        fromaccount.setBalance(fromaccount.getBalance() - ammount);
        toaccount.setBalance(toaccount.getBalance() + ammount);

        accountRepo.save(fromaccount);
        accountRepo.save(toaccount);

        Transaction transaction = Transaction.builder()
                .amount(ammount)
                          .transactionType(TransactionType.TRANSFER)
                                     .transactionDate(LocalDateTime.now())
                                               .description(description)
                                                        .fromAccount(fromaccount)
                                                               .toAccount(toaccount)
                                                                       .build();
        return transactionRepo.save(transaction);
    }

    public Transaction getTransactionById(long id) {
        return transactionRepo.findById(id).orElse(null);
    }

    public void deleteTransaction(long id) {
         transactionRepo.deleteById(id) ;
    }

    public List<Transaction> getTransactionByaccountId(Long accountId) {
        List<Transaction> transactions = new ArrayList<>();

        transactions.addAll(
                transactionRepo.findByFromAccountAccountId(accountId));

        transactions.addAll(
                transactionRepo.findByToAccountAccountId(accountId));

        return transactions;
    }
    }

