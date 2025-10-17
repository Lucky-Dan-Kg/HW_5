public class HW_5 {
    // Hello Sensei :D

    public static void main(String[] args) {

        Boss boss = new Boss();
        boss.setHp(700);
        boss.setDamage(50);
        boss.setDefenseType("Magic defense");

        System.out.println("------ BOSS >:P ------");
        System.out.println("HP: " + boss.getHp());
        System.out.println("Damage: "+boss.getDamage());
        System.out.println("Defense type: "+boss.getDefenseType());

        Hero[] heroes = createHeroes();
        System.out.println("----- HEROES :) -----");
        for (int i = 0; i < heroes.length; i++) {
            System.out.println("Hero " + (i + 1) +
                    " | HP: " + heroes[i].getHp() +
                    " | Damage: " + heroes[i].getDamage() +
                    " | Skill: " + heroes[i].getSuperSkill());
        }
    }
    public static Hero[] createHeroes() {
        Hero hero1 = new Hero(210, 25, "Fire ball");
        Hero hero2 = new Hero(250, 30);
        Hero hero3 = new Hero(280, 20, "Guaranteed critical damage");

        Hero[] heroes = {hero1, hero2, hero3};
        return heroes;
    }
}