package org.example;


import java.util.*;
import java.util.stream.Collectors;

/**
 * Анализатор статистики покерного турнира с использованием игральных костей
 */
public class DiceTournamentAnalyzer {
    private final List<Player> players;

    public DiceTournamentAnalyzer(List<Player> players) {
        this.players = new ArrayList<>(players);
    }

    // 1. Средний результат бросков
    public Map<Player, Double> getAverageRolls() {
        Map<Player, Double> averages = new HashMap<>();
        for (Player player : players) {
            double average = player.getRollsHistory().stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);
            averages.put(player, Math.round(average * 10.0) / 10.0);
        }
        return averages;
    }

    // 2. Топ-3 игроков с самым высоким средним
    public List<Player> getTop3ByAverage() {
        return getAverageRolls().entrySet().stream()
                .sorted(Map.Entry.<Player, Double>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // 3. "Неудачники" – ≥3 раза выпала 1
    public List<Player> getUnluckyPlayers() {
        return players.stream()
                .filter(player -> Collections.frequency(player.getRollsHistory(), 1) >= 3)
                .collect(Collectors.toList());
    }

    // 4. "Везунчики" – ≥4 раза выпала 6
    public List<Player> getLuckyPlayers() {
        return players.stream()
                .filter(player -> Collections.frequency(player.getRollsHistory(), 6) >= 4)
                .collect(Collectors.toList());
    }

    // 5. Группировка игроков по фишкам
    public Map<String, List<Player>> groupByChips() {
        Map<String, List<Player>> groups = new HashMap<>();

        for (Player player : players) {
            int chips = player.getChips();
            String group;

            if (chips > 1000) {
                group = ">1000";
            } else if (chips >= 500) {
                group = "500-1000";
            } else {
                group = "<500";
            }

            groups.computeIfAbsent(group, k -> new ArrayList<>()).add(player);
        }

        return groups;
    }

    // 6. "Стабильные кости" – ≥8 из 10 бросков ≥4
    public List<Player> getStableDicePlayers() {
        return players.stream()
                .filter(player -> player.getRollsHistory().stream()
                        .filter(roll -> roll >= 4)
                        .count() >= 8)
                .collect(Collectors.toList());
    }

    // 7. "Рисковые игроки" – ≥2 раза подряд выпадала 1
    public List<Player> getRiskyPlayers() {
        return players.stream()
                .filter(player -> {
                    List<Integer> rolls = player.getRollsHistory();
                    for (int i = 0; i < rolls.size() - 1; i++) {
                        if (rolls.get(i) == 1 && rolls.get(i + 1) == 1) {
                            return true;
                        }
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }

    // 8. "Сбалансированные кости" – все числа от 1 до 6 выпали хотя бы раз
    public List<Player> getBalancedDicePlayers() {
        return players.stream()
                .filter(player -> new HashSet<>(player.getRollsHistory()).size() == 6)
                .collect(Collectors.toList());
    }

    // 9. "Индекс удачи" = (сумма бросков) / (6 × 10) × chips
    public Map<Player, Double> getLuckIndex() {
        Map<Player, Double> luckIndexes = new HashMap<>();

        for (Player player : players) {
            int sum = player.getRollsHistory().stream().mapToInt(Integer::intValue).sum();
            double luckIndex = (sum / 60.0) * player.getChips();
            luckIndexes.put(player, Math.round(luckIndex * 100.0) / 100.0);
        }

        return luckIndexes;
    }

    // 10. Игрок с наибольшей дисперсией
    public Player getMostVariantPlayer() {
        return players.stream()
                .max(Comparator.comparingDouble(this::calculateVariance))
                .orElse(null);
    }

    private double calculateVariance(Player player) {
        double average = getAverageRolls().get(player);
        return player.getRollsHistory().stream()
                .mapToDouble(roll -> Math.pow(roll - average, 2))
                .average()
                .orElse(0.0);
    }
}