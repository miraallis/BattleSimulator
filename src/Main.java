/*
Hello! This is a fun Java mini-game that I'm working on! It is meant to be a bit annoying with it's horrible RNG, as any
good game is! Please enjoy!
This is property of Mira Allis and is my sole work.*/

//importing Java utilities that I would like you use
import java.util.Scanner;
import java.util.NoSuchElementException;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String name = "";
        System.out.println("Please enter your name.");
        name = scan.nextLine();
        System.out.println("\nHello, " + name + "! Welcome to Mira's super cool fighting simulator!");
        System.out.println("\nWhich class would you like to be from the following choices: Mage, Melee, or Ranged?");
        Player player = playerClassChoice(scan);
        //eventually want to add a difficulty level in here
        printstats(player);
        System.out.println("\nYou're now ready for battle, " + name + "!");
        System.out.println("\nLevel 1:");
        levelOne(player);
        System.out.println("\nLevel 2:");
        levelTwo(player);
        System.out.println("\nLevel 3:");
        levelThree(player);
        System.out.println("\n\nWhew! That got pretty dicey there for a minute! Here is a healing potion for your troubles!");
        player.health += 50;
        System.out.println("Current player health: " + player.health);
        System.out.println("\nOnly one fight left!");
        bossFight(player);
        System.out.println("You beat the game! Congratulations! ^-^");
        scan.close();
        System.exit(0);
    }
    //Below are the different methods that are used within main!

    //this method allows the player to select which class they want to be and loops until they pick a valid class
    public static Player playerClassChoice(Scanner scan) {
        //loops until a return
        while(true) {
            String input = scan.nextLine();
            if(input.equalsIgnoreCase("Mage")) {
                //return Mage player object
                return new Mage();
            }
            else if(input.equalsIgnoreCase("Melee")){
                //return Melee player object
                return new Melee();
            }
            else if(input.equalsIgnoreCase("Ranged")) {
                //return Ranged player object
                return new Ranged();
            }
            else {
                //In case the player doesn't pick a valid class
                System.out.println("Please enter a valid class!");
            }
        }
    }
    //this method prints the current stats of the player
    public static void printstats(Player player) {
        System.out.println("\nHere are your current stats:");
        System.out.println("Health: " + player.health);
        System.out.println("Damage: " + player.damage);
        System.out.println("Armor: " + player.armor);
        System.out.println("Weapon: " + player.weapon);
        System.out.println("Armor Type: " + player.armorType);
        System.out.println(player.message);
    }
    //Create enemy object and call the battle method with the player and the enemy created
    //Return player with reduced health from combat OR end the program because they died. 
    //The skeleton should be a very easy enemy to get the player acquainted with how the game works!
    public static Player levelOne(Player player) {
        Skeleton skeleton = new Skeleton();
        battle(player, skeleton);
        return player;
    }
    //Create enemy object and call the battle method with the player and the enemy created
    //Return player with reduced health from combat OR end the program because they died. 
    //I wanted the witch to be pretty dangerous if she rolls high.
    public static Player levelTwo(Player player) {
        Witch witch = new Witch();
        battle(player, witch);
        return player;
    }
    //This is the last normal level before the boss fight!
    public static Player levelThree(Player player) {
        Ogre ogre = new Ogre();
        battle(player, ogre);
        return player;
    }
    public static Player bossFight(Player player) {
        Boss boss = new Boss();
        battle(player, boss);
        return player;
    }
    //This method takes a player and enemy as parameters
    //Returns player with reduced health from combat OR end the program because they died. 
    public static Player battle(Player player, Enemy enemy) {
        Scanner scan = new Scanner(System.in);
        Random rng = new Random();
    
        System.out.println("\nAn enemy " + enemy.name + " has appeared!");
        System.out.println(enemy.annoyingDialogue);
        System.out.println("\nCommence battle! Type 'X' to attack!");
    
        while (enemy.health > 0) {
            try {
                String attack = scan.nextLine();
            
                //Player attacks
                if (attack.equalsIgnoreCase("X")) {
                    int yourAttack = player.damage * rng.nextInt(player.attackMultiplier);
                    System.out.println("You dealt " + yourAttack + " damage to the " + enemy.name + ".");
                    enemy.health -= yourAttack;
                } else {
                    System.out.println("YOU'RE STUNNED FOR THIS TURN AND DEALT NO DAMAGE!");
                }
                //Prevents the system from displaying negative health on the enemy
                if (enemy.health <= 0) {
                    System.out.println(enemy.name + " current health: " + 0);
                    break;
                }
                else {
                    System.out.println(enemy.name + " current health: " + enemy.health);
                }
        
                //Enemy attacks
                int enemyAttack = (enemy.damage * rng.nextInt(enemy.enemyAttackMultiplier)) - player.armor;
                if (enemyAttack >= 0) {
                    player.health -= enemyAttack;
                    System.out.println("The " + enemy.name + " dealt " + enemyAttack + " damage to you!");
                } else {
                    System.out.println("The " + enemy.name + " dealt 0 damage to you!");
                }
                //Prevents the system from displaying negative health on the player
                if (player.health <= 0) {
                    System.out.println("Your current health: " + 0);
                    System.out.println("\nYou were bested by the " + enemy.name + ". Game over.\n");
                    System.exit(0);
                }
                else {
                    System.out.println("Your current health: " + player.health);
                }
                System.out.println("Type 'X' to attack again!");
            }
            //Catches an exception that can happen with scanner and ruin the game
            catch(NoSuchElementException e) {
                System.out.println("No input detected! Please type 'X' to attack!");
                continue;
            }
        }
        //Do this when the loop ends (the enemy health is <= 0)
        System.out.println("Current player health: " + player.health);
        System.out.println("\n\nYou've defeated the " + enemy.name + "! Great job!");
        return player;
    }
}
