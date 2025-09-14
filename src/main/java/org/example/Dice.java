package org.example;

import java.util.Random;

/**
 * Класс, представляющий шестигранную игральную кость (D6)
 */
public class Dice {
    private final Random random;

    public Dice() {
        this.random = new Random();
    }

    /**
     * Бросок кости
     * @return случайное число от 1 до 6
     */
    public int roll() {
        return random.nextInt(6) + 1;
    }
}