package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

abstract class MyAbstractSpaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private int firePower;
    private int annualMaintenanceCost;

    public MyAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int annualMaintenanceCost) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
        this.firePower = 10; // Default fire power for all ships
        this.annualMaintenanceCost = annualMaintenanceCost;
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
    public int getAnnualMaintenanceCost() {
        return annualMaintenanceCost;
    }
}
