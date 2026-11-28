package kr.ac.kumoh.s20220897.w26w11_carddealer_java.controller;

import kr.ac.kumoh.s20220897.w26w11_carddealer_java.model.Card;
import kr.ac.kumoh.s20220897.w26w11_carddealer_java.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;

    @GetMapping("/cards/random")
    String getRandomCard(Model model) {
        cardService.dealCards(1);
        model.addAttribute("cards", cardService.getCards());
        return "cards";
    }
}
