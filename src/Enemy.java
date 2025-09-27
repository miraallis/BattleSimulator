public abstract class Enemy {
    String name;
    String annoyingDialogue;
    int health;
    int damage;
    int enemyAttackMultiplier;

    Enemy(String name, String dialogue, int health, int damage, int attackMultiplier) {
        this.name = name;
        this.annoyingDialogue = dialogue;
        this.health = health;
        this.damage = damage;
        this.enemyAttackMultiplier = attackMultiplier;
    }
}