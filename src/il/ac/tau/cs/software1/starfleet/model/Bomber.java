package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Bomber extends Fighter {
	private int numberOfTechnicians;
	static final int DEFAULT_COST = 5000;

	public Bomber(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return DEFAULT_COST + super.getWeaponsCost() * (10 - numberOfTechnicians) / 10;
	}

	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {
		return numberOfTechnicians;
	}

	@Override
	public String toString()
	{
		return super.toString(this.getClass().getSimpleName(), getAnnualMaintenanceCost()) + 
		"\n\tNumberOfTechnicians=" + numberOfTechnicians;
	}
}
