package org.example;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс, представляющий игрока в покерном турнире
 */
public class Player {
    private final String name;
    private final Dice dice;
    private int chips;
    private final List<Integer> rollsHistory;

    public Player(String name, Dice dice, int chips) {
        this.name = name;
        this.dice = dice;
        this.chips = chips;
        this.rollsHistory = new ArrayList<>();
    }

    /**
     * Совершает бросок кости и сохраняет результат в историю
     */
    public void makeRoll() {
        int result = dice.roll();
        rollsHistory.add(result);
    }


    public String getName() { return name; }
    public Dice getDice() { return dice; }
    public int getChips() { return chips; }
    public List<Integer> getRollsHistory() { return rollsHistory; }

    @Override
    public String toString() {
        return name + " (фишки: " + chips + ")";
    }
}