public class Pistol implements Weapon{

    private int bullets=6;


     public void fire() {
        bullets=bullets-1;
        System.out.println(    "ירייה מאקדח, כמות התחמושת שנשארה היא " + bullets);
    }


    public void reload() {
         bullets = 6;
        System.out.println("האקדח נטען");
    }


    public String getWeaponName() {
        return "Pistol";
    }


    public int getAmmoCount() {
        return bullets;

    }
}
