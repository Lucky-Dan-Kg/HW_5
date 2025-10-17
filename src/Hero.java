public class Hero {
    private int hp;
    private int damage;
    private String superSkill;

    public Hero(int hp, int damage, String superSkill) {
        this.hp = hp;
        this.damage = damage;
        this.superSkill = superSkill;
    }

    public Hero(int hp,int damage) {
        this.hp = hp;
        this.damage = damage;
        this.superSkill = "Don't have skill";
    }

    public int getHp() {
        return hp;
    }

    public int getDamage() {
        return damage;
    }

    public String getSuperSkill() {
        return superSkill;
    }
}
