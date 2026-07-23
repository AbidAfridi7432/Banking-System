package com.abid.BankingSystem.Controller;

import com.abid.BankingSystem.Entity.Card;
import com.abid.BankingSystem.Service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class CardController {

    @Autowired
    private CardService cardService;

    @PostMapping("card")
    public ResponseEntity<?> createCard(@RequestBody Card card){

       try {
       Card createCard = cardService.createCard(card);
       return new ResponseEntity<>(createCard, HttpStatus.CREATED);
    }catch (Exception e){
           return new ResponseEntity<>("Card not Created",HttpStatus.INTERNAL_SERVER_ERROR);
       }
   }


   @GetMapping("card/{id}")
    public ResponseEntity<Card> getCardById(@PathVariable long id) {

       Card card = cardService.getCardById(id);
       if (card != null) {
           return new ResponseEntity<>(card, HttpStatus.OK);

       } else
           return new ResponseEntity<>( HttpStatus.NOT_FOUND);
   }


    @PutMapping("card/{id}/active")
    public ResponseEntity<Card> ActiveCardById(@PathVariable long id){

        Card card = cardService.getCardById(id);
        if (card != null){

            cardService.ActiveCardById(id);
            return new ResponseEntity<>(card, HttpStatus.OK);

        }else
            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
    }


    @PutMapping("card/{id}/Block")
    public ResponseEntity<Card> blockCardById(@PathVariable long id){

        Card card = cardService.getCardById(id);
        if (card != null){
            cardService.BlocCardByID(id);
            return new ResponseEntity<>(card,HttpStatus.OK);
        }else
            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("card")
    public ResponseEntity<Card> deleteCard(@PathVariable long id){

        Card card = cardService.getCardById(id);
        if (card != null){
            cardService.deleteCardById(id);
            return new ResponseEntity<>(card, HttpStatus.OK);

        }else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
