package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */

	static Comparator<Spaceship> shipComparator = Comparator.comparing(Spaceship::getFirePower).reversed()
			.thenComparing(Spaceship::getCommissionYear, Comparator.reverseOrder())
			.thenComparing(Spaceship::getName);

	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> sortedFleet = new java.util.ArrayList<>(fleet);
		Collections.sort(sortedFleet, shipComparator);
		List<String> descriptions = new java.util.ArrayList<>();
		for (Spaceship ship : sortedFleet) {
			descriptions.add(ship.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> instanceCountMap = new java.util.HashMap<>();
		for (Spaceship ship : fleet) {
			String className = ship.getClass().getSimpleName();
			// Increment the count for this class name in the map
			instanceCountMap.put(className, instanceCountMap.getOrDefault(className, 0) + 1);
		}
		return instanceCountMap;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalCost = 0;
		for (Spaceship ship : fleet) {
			totalCost += ship.getAnnualMaintenanceCost();
		}
		return totalCost;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponNames = new HashSet<String>();
		for (Spaceship ship : fleet) {
			if (ship instanceof MyAbstractBattleship) {
				MyAbstractBattleship battleship = (MyAbstractBattleship) ship;
				for (Weapon weapon : battleship.getWeapon()) {
					weaponNames.add(weapon.getName());
				}
			}
		}
		return weaponNames;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> commanderMap = new HashMap<>();
		for (Spaceship ship : fleet) {
			Set<? extends CrewMember> crew = ship.getCrewMembers();
			if (crew.stream().anyMatch(Officer.class :: isInstance)){ // Check if ship has Officers
				Officer highestRankOfficer = null;
				
				for (CrewMember crewMember : crew) {
					if (crewMember instanceof Officer crewOfficer) {
						if (highestRankOfficer == null || crewOfficer.getRank().compareTo(highestRankOfficer.getRank()) > 0) {
							highestRankOfficer = crewOfficer;
						}
					}
				}
				commanderMap.put(highestRankOfficer, ship);
			}
		}
		return commanderMap;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */

	// static Comparator<Spaceship> shipComparator = Comparator.comparing(Spaceship::getFirePower).reversed()
	// 		.thenComparing(Spaceship::getCommissionYear, Comparator.reverseOrder())
	// 		.thenComparing(Spaceship::getName);

	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> rankCountMap = new HashMap<>();
		for (Spaceship ship : fleet) {
			Set<? extends CrewMember> crew = ship.getCrewMembers();
			if (crew.stream().anyMatch(Officer.class :: isInstance)){
				for (CrewMember crewMember : crew) {
					if (crewMember instanceof Officer crewOfficer) {
						rankCountMap.put(crewOfficer.getRank(), rankCountMap.getOrDefault(crewOfficer.getRank(), 0) + 1);
					}
				}
			}
		}
		List<Map.Entry<OfficerRank, Integer>> entryList = new ArrayList<>(rankCountMap.entrySet());
		entryList.sort(Map.Entry.<OfficerRank, Integer>comparingByValue().thenComparing(Map.Entry.comparingByKey()));
		return entryList;
	}

}
