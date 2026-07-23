package com.abid.BankingSystem.Controller;

import com.abid.BankingSystem.Entity.Transaction;
import com.abid.BankingSystem.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/transactions")
public class  TransactionController {


    @Autowired
    private TransactionService transactionService;

    @GetMapping("transaction")
    public ResponseEntity<List<Transaction>> getTransaction(){
        return new ResponseEntity<>(transactionService.getAllTransaction(), HttpStatus.OK);
    }

    @PostMapping("/deposit")
    public ResponseEntity<Transaction> deposit(@RequestParam Long accountId,
                                               @RequestParam Double amount,
                                               @RequestParam String description){
        return new ResponseEntity<>(transactionService.deposit(accountId,amount, description), HttpStatus.OK);

    }

    @PostMapping("/withdraw")
    public ResponseEntity<Transaction> withdraw(@RequestParam Long accountId,
                                                @RequestParam Double amount,
                                                @RequestParam String description){
        return new ResponseEntity<>(transactionService.withdraw(accountId,amount,description), HttpStatus.CREATED);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transfer(@RequestParam Long fromaccountId,
                                                @RequestParam Long toaccountId,
                                                @RequestParam Double ammount,
                                                @RequestParam String description){
        return new ResponseEntity<>(transactionService.transfer(fromaccountId,toaccountId ,ammount, description), HttpStatus.OK);
    }


@GetMapping("transaction/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable long id){

        Transaction transaction = transactionService.getTransactionById(id);
        if (transaction != null ){
            return new ResponseEntity<>(HttpStatus.OK);
        }else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @GetMapping("transaction/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactionByAccountId(@PathVariable Long accountId){

        return new ResponseEntity<>(transactionService.getTransactionByaccountId(accountId), HttpStatus.OK);
    }


    @DeleteMapping("trnasaction")
    public ResponseEntity<?> deleteTransaction(@PathVariable long id){

        Transaction transaction = transactionService.getTransactionById(id);

        if (transaction!= null){
            transactionService.deleteTransaction(id);
            return new ResponseEntity<>(HttpStatus.OK);
            }else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

