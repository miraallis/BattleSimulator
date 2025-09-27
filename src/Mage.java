class Mage extends Player{
    //Mage is definitely overtuned and needs some balance!
    Mage() {
        this.health = 100;
        this.damage = 15;
        this.attackMultiplier = 4;
        this.armor = 0;
        this.weapon = "Wand";
        this.armorType = "Cloak";
        this.message = "The best defense is offense! Blow up your enemies before they can kill you!";
    }
}