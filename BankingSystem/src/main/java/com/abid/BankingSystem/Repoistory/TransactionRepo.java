package com.abid.BankingSystem.Repoistory;

import com.abid.BankingSystem.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction, Long> {


//    List<Transaction> findByFromAccountId(Long accountId);
//
//    List<Transaction> findByToAccountId(Long accountId);

    List<Transaction> findByFromAccountAccountId(Long accountId);

    List<Transaction> findByToAccountAccountId(Long accountId);

}
