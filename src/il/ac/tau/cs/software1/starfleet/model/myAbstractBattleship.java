package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.List;

abstract class MyAbstractBattleship extends MyAbstractSpaceship {
    private List<Weapon> weapons;

    public MyAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }

    // Helper method
    public int getWeaponMaintenanceCost() {
        return this.getWeapon().stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
    }

    @Override
    public int getFirePower() {
        return this.getWeapon().stream().mapToInt(Weapon::getFirePower).sum() + super.getFirePower();
    }
}
