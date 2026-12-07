package br.edu.insper.desagil.sd.atkins;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class Meal {
    private LocalTime time;
    private Map<Food, Double> weights;

    public Meal(LocalTime time) {
        this.time = time;
        this.weights = new HashMap<>();
    }

    public LocalTime getTime() {
        return time;
    }

    public Map<Food, Double> getWeights() {
        return weights;
    }

    public void add(Food food, double weight) {
        weights.put(food, weight);
    }
}
