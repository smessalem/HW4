package il.ac.tau.cs.software1.starfleet.model;
import java.util.HashSet;
import java.util.Set;

abstract class MyAbstractBattleship extends MyAbstractSpaceship {
    private Set<Weapon> weapons;

    public MyAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int annualMaintenanceCost) {
        super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost);
        this.weapons = new HashSet<>();
    }

    public Set<Weapon> getWeapon() {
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
