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
	static final int DEFAULT_COST = 3000;
	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers, MyAbstractSpaceship.BASIC_FIREPOWER);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}


	@Override
	public int getAnnualMaintenanceCost() {
		return DEFAULT_COST + 5 * cargoCapacity + 3 * passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return passengerCapacity;
	}

	@Override
	public String toString() {
		return this.getClass().getSimpleName() +
		"\n\t" + super.toString() +
		"\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost() +
		"\n\tCargoCapacity=" + getCargoCapacity() +
		"\n\tPassengerCapacity=" + getPassengerCapacity();
	}
}
