import org.example.Dice;
import org.example.DiceTournamentAnalyzer;
import org.example.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тестовый класс для DiceTournamentAnalyzer
 */
class DiceTournamentAnalyzerTest {
    private List<Player> players;
    private DiceTournamentAnalyzer analyzer;

    @BeforeEach
    void setUp() {
        players = List.of(
                new Player("Alice", new Dice(), 1000),
                new Player("Bob", new Dice(), 750),
                new Player("Charlie", new Dice(), 500),
                new Player("David", new Dice(), 1200),
                new Player("Eva", new Dice(), 300)
        );

        // Симулируем конкретные броски для тестов
        // Alice: среднее 4.3, стабильная
        players.get(0).getRollsHistory().addAll(List.of(4, 5, 4, 5, 4, 5, 4, 5, 4, 5));

        // Bob: 3 единицы, неудачник
        players.get(1).getRollsHistory().addAll(List.of(1, 1, 1, 2, 3, 4, 5, 6, 2, 3));

        // Charlie: 4 шестерки, везунчик
        players.get(2).getRollsHistory().addAll(List.of(6, 6, 6, 6, 5, 5, 4, 4, 3, 3));

        // David: сбалансированные кости (все числа от 1 до 6)
        players.get(3).getRollsHistory().addAll(List.of(1, 2, 3, 4, 5, 6, 1, 2, 3, 4));

        // Eva: две единицы подряд, рисковый игрок
        players.get(4).getRollsHistory().addAll(List.of(1, 1, 2, 2, 3, 3, 4, 4, 5, 5));

        analyzer = new DiceTournamentAnalyzer(players);
    }

    @Test
    void testGetAverageRolls() {

        Map<Player, Double> averages = analyzer.getAverageRolls();
        assertEquals(4.5, averages.get(players.get(0)));
        assertTrue(averages.get(players.get(1)) < 3.0);
    }

    @Test
    void testGetTop3ByAverage() {
        List<Player> top3 = analyzer.getTop3ByAverage();

        assertEquals(3, top3.size());
        assertEquals("Charlie", top3.get(0).getName());

    }

    @Test
    void testGetUnluckyPlayers() {
        List<Player> unlucky = analyzer.getUnluckyPlayers();
        assertEquals(1, unlucky.size());
        assertEquals("Bob", unlucky.get(0).getName());
    }

    @Test
    void testGetLuckyPlayers() {
        List<Player> lucky = analyzer.getLuckyPlayers();
        assertEquals(1, lucky.size());
        assertEquals("Charlie", lucky.get(0).getName());
    }

    @Test
    void testGetLuckIndex() {
        Map<Player, Double> luckIndexes = analyzer.getLuckIndex();
        assertTrue(luckIndexes.get(players.get(0)) > 700);
    }

    @Test
    void testGetMostVariantPlayer() {
        Player mostVariant = analyzer.getMostVariantPlayer();
        assertNotNull(mostVariant);
    }

    @Test
    void testGetBalancedDicePlayers() {
        List<Player> balanced = analyzer.getBalancedDicePlayers();

        assertEquals(2, balanced.size()); // David и Bob
        assertTrue(balanced.stream().anyMatch(p -> p.getName().equals("David")));
        assertTrue(balanced.stream().anyMatch(p -> p.getName().equals("Bob")));
    }

    @Test
    void testGroupByChips() {
        Map<String, List<Player>> groups = analyzer.groupByChips();

        assertEquals(3, groups.size());
        assertEquals(1, groups.get(">1000").size());
        assertEquals(3, groups.get("500-1000").size());
        assertEquals(1, groups.get("<500").size());

        @Test
        void testGetStableDicePlayers () {
            List<Player> stable = analyzer.getStableDicePlayers();

            assertEquals(2, stable.size());
            assertTrue(stable.stream().anyMatch(p -> p.getName().equals("Alice")));
            assertTrue(stable.stream().anyMatch(p -> p.getName().equals("Charlie")));
        }
    }