package org.model.food;

public class Food {
    String name, allergens, ingredients;
    float serving, calories, pricePerDish;

    public Food() {
    }

    public Food(String name, String allergens, String ingredients, float serving, float calories, float pricePerDish) {
        this.name = name;
        this.allergens = allergens;
        this.ingredients = ingredients;
        this.serving = serving;
        this.calories = calories;
        this.pricePerDish = pricePerDish;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAllergens(String allergens) {
        this.allergens = allergens;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public void setServing(float serving) {
        this.serving = serving;
    }

    public void setCalories(float calories) {
        this.calories = calories;
    }

    public void setPricePerDish(float pricePerDish) {
        this.pricePerDish = pricePerDish;
    }

    public String getName() {
        return name;
    }

    public String getAllergens() {
        return allergens;
    }

    public String getIngredients() {
        return ingredients;
    }

    public float getServing() {
        return serving;
    }

    public float getCalories() {
        return calories;
    }

    public float getPricePerDish() {
        return pricePerDish;
    }
}
