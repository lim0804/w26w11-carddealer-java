package kr.ac.kumoh.s20220897.w26w11_carddealer_java.repository;

import kr.ac.kumoh.s20220897.w26w11_carddealer_java.model.Card;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MemoryCardRepository implements CardRepository {
    private final List<Card> cards = new ArrayList<>();

    @Override
    public List<Card> cards() {
        return List.copyOf(cards);
    }

    @Override
    public void save(Card card) {
        if (!cards.contains(card)) {
            cards.add(card);
        }
    }

    @Override
    public void deleteAll() {
        cards.clear();
    }


}
