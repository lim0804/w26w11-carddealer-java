package kr.ac.kumoh.s20220897.w26w11_carddealer_java.service;


import kr.ac.kumoh.s20220897.w26w11_carddealer_java.model.Card;
import kr.ac.kumoh.s20220897.w26w11_carddealer_java.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class CardService {
    private static final String[] SUIT = {"spades", "hearts", "diamonds", "clubs"};
    private static final String[] RANKS = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "jack", "queen", "king", "ace" };


    private final CardRepository repository;

    public List<Card> getCards() {
        return repository.cards();
    }

    public void dealCards(int count) {
        repository.deleteAll();

        List<Integer> numbers = IntStream.range(0, 52).boxed().collect(Collectors.toList());
        Collections.shuffle(numbers);
        List<Integer> picked = numbers.stream()
                .limit(count)
                .sorted()
                .toList();

        for (int number : picked) {
            String suit = SUIT[number/ RANKS.length];
            String rank = RANKS[number % RANKS.length];
            repository.save(new Card(rank, suit));

        }

    }
}
