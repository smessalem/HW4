package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends MyAbstractSpaceship {
	private int cargoCapacity;
	private int passengerCapacity;
	private static final int ANNUAL_MAINTENANCE_COST = 3000;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers); // annualMaintenanceCost is not used in TransportShip
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return this.cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return this.passengerCapacity;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return ANNUAL_MAINTENANCE_COST + (this.getCargoCapacity() * 5) + (this.getPassengerCapacity() * 3);
	}

	@Override
	public String toString() {
		String desc = super.toString();
		desc += String.format("\n\tCargoCapacity=%d\n\tPassengerCapacity=%d", cargoCapacity, passengerCapacity);
		return desc;
	}
}
