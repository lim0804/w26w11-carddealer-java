package kr.ac.kumoh.s20220897.w26w11_carddealer_java.model;

public record Card(String rank , String suit) {
    public String imageName() {
        return rank + "_of_" + suit + ".png";
    }
}