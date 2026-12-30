package il.ac.tau.cs.software1.starfleet.model;


import java.util.Collection;
import java.util.Comparator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		Comparator<Spaceship> order = Comparator.comparingInt(Spaceship::getFirePower)
			.thenComparing(Spaceship::getCommissionYear)
			.thenComparing(Spaceship::getName);
		
		return fleet.stream().sorted(order).map(Spaceship::toString).collect(Collectors.toList());
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		return fleet.stream()
			.collect(Collectors.groupingBy(s -> s.getClass().getSimpleName(), 
			Collectors.summingInt(s -> 1)));

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		return fleet.stream().mapToInt(Spaceship::getAnnualMaintenanceCost).sum();
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
    	return fleet.stream()
            .filter(u -> u instanceof Fighter)
            .map(u -> (Fighter) u)
            .flatMap(u -> u.getWeapon().stream())
            .map(Weapon::getName)
            .collect(Collectors.toSet());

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
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		return fleet.stream()
			.flatMap(ship -> ship.getCrewMembers().stream()
				.filter(u -> u instanceof Officer)
				.map(u -> (Officer) u)
				.max(Comparator.comparing(Officer::getRank))
				.map(m -> Map.entry(m, ship))
				.stream())
			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
			
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> counts = fleet.stream()
			.flatMap(ship -> ship.getCrewMembers().stream())
			.filter(m -> m instanceof Officer)
			.map(m -> (Officer) m)
			.collect(Collectors.groupingBy(Officer::getRank, Collectors.summingInt(m -> 1)));
		return counts.entrySet().stream()
			.sorted(Comparator.comparingInt(Map.Entry<OfficerRank, Integer>::getValue)
			.thenComparing(Map.Entry::getKey))
			.collect(Collectors.toList());
	}
}
