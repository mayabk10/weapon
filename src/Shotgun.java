public class Shotgun implements Weapon{
    private int bullets=3;
    public void fire() {
        bullets=bullets-1;
        System.out.println(    "ירייה משוטגאן, כמות התחמושת שנשארה היא " + bullets);
    }


    public void reload() {
        bullets=3;
        System.out.println("השוטגאן נטען");
    }


    public String getWeaponName() {
        return "Shotgun";
    }


    public int getAmmoCount() {
        return bullets;
    }
}
