package com.abid.BankingSystem.Controller;

import com.abid.BankingSystem.Entity.Account;
import com.abid.BankingSystem.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class AccountController {


    @Autowired
    private AccountService accountService;

    @GetMapping("account")
    public ResponseEntity<List<Account>> GetAllAccount(){

        return new ResponseEntity<>(accountService.getAllAccounts(), HttpStatus.OK);
    }


    @GetMapping("account/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable long id) {

        Account account = accountService.getAccountsById(id);

        if (account != null)
            return new ResponseEntity<>(account,HttpStatus.OK);
    else {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping("account")
    public ResponseEntity<?> createAccount(@RequestBody Account account){

        try {
            Account createAccount = accountService.createAccount(account);
            return new ResponseEntity<>(createAccount, HttpStatus.CREATED);

        }catch (Exception e){
            return new ResponseEntity<>("ACCOUNT NOT CREATED", HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    @PutMapping("account/{id}")
    public ResponseEntity<?> updateAccount(@PathVariable long id, @RequestBody Account account) {

        Account updateAccount = accountService.updateAccount(id, account);

        if (updateAccount != null)
        return new ResponseEntity<>(updateAccount, HttpStatus.OK);

        else
            return new ResponseEntity<>("Not Updated", HttpStatus.INTERNAL_SERVER_ERROR);

    }

    @DeleteMapping("account/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable long id) {

        Account account = accountService.getAccountsById(id);

        if (account != null) {
            accountService.deleteById(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);

        }else
            return new ResponseEntity<>("Not Deleted", HttpStatus.BAD_REQUEST);
    }




    @PostMapping("close/{id}")
    public ResponseEntity<Account> closeAccount(@PathVariable long id){

        Account account = accountService.getAccountsById(id);
        if (account != null) {
            accountService.closeAccountById(id);

            return new ResponseEntity<>(account, HttpStatus.OK);
        }else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }


        @PostMapping("freeze/{id}")
    public ResponseEntity<Account> freezeAccount(@PathVariable long id){
         Account account = accountService.getAccountsById(id);

         if (account != null){
             accountService.freezeAccountById(id);
             return new ResponseEntity<>(account, HttpStatus.OK);

         }else
             return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        @PostMapping("Activate/{id}")
    public ResponseEntity<Account> activateAccount(@PathVariable long id){

        Account account = accountService.getAccountsById(id);

        if (account != null){
            accountService.activateAccountById(id);

            return new ResponseEntity<>(account, HttpStatus.OK);
        }else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

