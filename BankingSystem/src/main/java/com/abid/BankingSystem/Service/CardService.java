package com.abid.BankingSystem.Service;

import com.abid.BankingSystem.Entity.Card;
import com.abid.BankingSystem.Enum.CardStatus;
import com.abid.BankingSystem.Repoistory.CardRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CardService {

    @Autowired
    private CardRepo cardRepo;

    public Card createCard(@RequestBody Card card) {
      return cardRepo.save(card);
    }


    public Card getCardById(long id) {
        return cardRepo.findById(id).orElse(null);
    }


    public void deleteCardById(long id) {
         cardRepo.deleteById(id);
    }


    public void BlocCardByID(long id) {
        Card card = cardRepo.findById(id).orElseThrow(()->
                new RuntimeException("Card Not Found"));

        card.setStatus(CardStatus.BLOCK);
       cardRepo.save(card);
    }

    public void ActiveCardById(long id) {
        Card card = cardRepo.findById(id).orElseThrow(()->
                new RuntimeException("Card Not Found"));

        card.setStatus(CardStatus.ACTIVE);
        cardRepo.save(card);
    }
}
