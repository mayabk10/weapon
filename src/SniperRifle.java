public class SniperRifle implements Weapon{

    private int bullets=1;
    public void fire() {
        bullets = bullets-1;
        System.out.println(    "ירייה מרובה צלפים, כמות התחמושת שנשארה היא " + bullets);

    }


    public void reload() {
        bullets=1;
        System.out.println("הרובה צלפים נטען");
    }


    public String getWeaponName() {
        return "SniperRifle";
    }


    public int getAmmoCount() {
        return bullets;
    }
}
