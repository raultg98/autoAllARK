package com;

public class Leveler {
	private AutoClicker bot;
    private Config config;

    public Leveler(AutoClicker bot, Config config) {
        this.bot = bot;
        this.config = config;
    }

    private void clickStat(String statKey, int times) {
        int x = config.getX(statKey);
        int y = config.getY(statKey);

        for (int i = 0; i < times; i++) {
            bot.move(x, y);
            bot.click();
        }
    }

    public void subirNiveles(int vida, int stam, int oxigeno, int food, int weight, int damage) {

        clickStat("nivelesVida", vida);
        clickStat("nivelesStam", stam);
        clickStat("nivelesOxigeno", oxigeno);
        clickStat("nivelesFood", food);
        clickStat("nivelesWeight", weight);
        clickStat("nivelesDamage", damage);

        System.out.println("Niveles aplicados.");
    }
    
    public void subirNivelesSinOxi(int vida, int stam, int food, int weight, int damage) {

        clickStat("nivelesVida", vida);
        clickStat("nivelesStam", stam);
        clickStat("nivelesOxigeno", food);
        clickStat("nivelesFood", weight);
        clickStat("nivelesWeight", damage);

        System.out.println("Niveles aplicados sin Oxigeno.");
    }
}
