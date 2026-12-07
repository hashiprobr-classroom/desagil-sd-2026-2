package br.edu.insper.desagil.sd.atkins;

public class Food {
    private String name;
    private int calories;
    private int proteins;
    private int carbohydrates;

    public Food(String name, int calories, int proteins, int carbohydrates) {
        this.name = name;
        this.calories = calories;
        this.proteins = proteins;
        this.carbohydrates = carbohydrates;
    }

    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }

    public int getProteins() {
        return proteins;
    }

    public int getCarbohydrates() {
        return carbohydrates;
    }
}
