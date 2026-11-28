package kr.ac.kumoh.s20220897.w26w11_carddealer_java.model;

public record Card(String rank , String suit) {
    public String imageName() {
        String name = rank + "_of_" + suit;
        if(rank.equals("jack") || rank.equals("queen") || rank.equals("king") ) {
            name += "2";
        }
        return name + ".png";
}
}