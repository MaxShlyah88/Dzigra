package org.example;
import java.util.List;

/**
 * Главный класс для демонстрации работы анализатора
 */
public class Main {
    public static void main(String[] args) {

        List<Player> players = List.of(
                new Player("Alice", new Dice(), 1000),
                new Player("Bob", new Dice(), 750),
                new Player("Charlie", new Dice(), 500),
                new Player("David", new Dice(), 1200),
                new Player("Eva", new Dice(), 300)
        );


        players.forEach(player -> {
            for (int i = 0; i < 10; i++) {
                player.makeRoll();
            }
        });


        DiceTournamentAnalyzer analyzer = new DiceTournamentAnalyzer(players);

        System.out.println("=== РЕЗУЛЬТАТЫ АНАЛИЗА ПОКЕРНОГО ТУРНИРА ===");
        System.out.println();

        System.out.println("1. Средние результаты бросков:");
        analyzer.getAverageRolls().forEach((player, avg) ->
                System.out.println("   " + player.getName() + ": " + avg));
        System.out.println();

        System.out.println("2. Топ-3 игроков по среднему результату:");
        analyzer.getTop3ByAverage().forEach(player ->
                System.out.println("   " + player.getName()));
        System.out.println();

        System.out.println("3. Неудачники (≥3 раза выпала 1):");
        analyzer.getUnluckyPlayers().forEach(player ->
                System.out.println("   " + player.getName()));
        System.out.println();

        System.out.println("4. Везунчики (≥4 раза выпала 6):");
        analyzer.getLuckyPlayers().forEach(player ->
                System.out.println("   " + player.getName()));
        System.out.println();

        System.out.println("7. Рисковые игроки (≥2 раза подряд выпала 1):");
        analyzer.getRiskyPlayers().forEach(player ->
                System.out.println("   " + player.getName()));
    }

}
