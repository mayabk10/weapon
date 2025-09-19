//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Player player = new Player();
        Weapon weapon1 = new Pistol();
        Weapon weapon2 = new SniperRifle();
        Weapon weapon3 = new Shotgun();
        player.attack();
        player.pickUpWeapon(weapon1);
        player.attack();
        player.attack();
        player.attack();
        player.attack();
        player.pickUpWeapon(weapon2);
        player.attack();
        player.attack();
        player.attack();
        player.pickUpWeapon(weapon3);
        player.attack();
        player.attack();
        player.attack();
        player.attack();



        }
    }
