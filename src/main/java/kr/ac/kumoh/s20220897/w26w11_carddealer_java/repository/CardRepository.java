package kr.ac.kumoh.s20220897.w26w11_carddealer_java.repository;

import kr.ac.kumoh.s20220897.w26w11_carddealer_java.model.Card;

import java.util.List;
import java.util.Optional;

public interface CardRepository {
    List<Card> cards();
    void save(Card card);
    void deleteAll();

}
