package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.Objects;

abstract class MyAbstractSpaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private int firePower;

    public MyAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
        this.firePower = 10; // Default fire power for all ships
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    @Override
    public int getFirePower() {
        return firePower;
    }

    @Override
    public abstract int getAnnualMaintenanceCost();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MyAbstractSpaceship other = (MyAbstractSpaceship) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return String.format("%s\n\tName=%s\n\tCommissionYear=%d\n\tMaximalSpeed=%.1f\n\tFirePower=%d\n\tCrewMembers=%d\n\tAnnualMaintenanceCost=%d",
                this.getClass().getSimpleName(), name, commissionYear, maximalSpeed, this.getFirePower(), crewMembers.size(), this.getAnnualMaintenanceCost());
    }
}
