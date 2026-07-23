package com.abid.BankingSystem.Repoistory;

import com.abid.BankingSystem.Entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepo extends JpaRepository< Card, Long> {
}
