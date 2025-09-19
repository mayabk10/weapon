public class Player {
    private Weapon weapon;

    public void pickUpWeapon(Weapon weapon){
        this.weapon=weapon;
        System.out.println("השחקן הרים " + weapon.getWeaponName());
    }
    public void attack(){
        if(weapon == null){
            System.out.println("השחקן לא חמוש");
        }
        else{
            if(weapon.getAmmoCount() == 0){
                weapon.reload();
                weapon.fire();
            }
            else{
                weapon.fire();
            }
        }
    }
}
