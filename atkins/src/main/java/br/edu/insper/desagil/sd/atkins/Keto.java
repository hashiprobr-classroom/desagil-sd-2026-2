// OBS: Long/long é simplesmente um inteiro
// que suporta números maiores que Integer/int.

package br.edu.insper.desagil.sd.atkins;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Keto {
    private Map<Long, List<Meal>> schedule;

    public Keto() {
        this.schedule = new HashMap<>();
    }

    public Map<Long, List<Meal>> getSchedule() {
        return schedule;
    }

    public List<Meal> obtainMeal(LocalDate date) {
        long key = date.toEpochDay();
        return schedule.get(key);
    }

    public void addMeal(LocalDate date, Meal newMeal) {
        Map<Long, List<Meal>> schedule = getSchedule();
        long key = date.toEpochDay();
        List<Meal> meals;

        if (schedule.containsKey(key)) {
            meals = schedule.get(key);

            Map<Food, Double> weights;
            int total = 0;

            for (Meal meal : meals) {
                weights = meal.getWeights();
                for (Food food : weights.keySet()) {
                    total += food.getCarbohydrates() * weights.get(food);
                }
            }

            weights = newMeal.getWeights();
            for (Food food : weights.keySet()) {
                total += food.getCarbohydrates() * weights.get(food);
            }

            if (total > 2500) {
                return;
            }
        } else {
            Map<Food, Double> weights;
            int total = 0;

            weights = newMeal.getWeights();
            for (Food food : weights.keySet()) {
                total += food.getCarbohydrates() * weights.get(food);
            }

            if (total > 2500) {
                return;
            }

            meals = new ArrayList<>();
            schedule.put(key, meals);
        }

        meals.add(newMeal);
    }
}
