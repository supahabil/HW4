package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends MyAbstractSpaceship {
	private List<Weapon> weapons;
	static final int DEFAULT_COST = 2500;

	// You may change the type of the parameter crewMembers to Set<? extends CrewMember>
	public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, 
			(MyAbstractSpaceship.BASIC_FIREPOWER + weapons.stream().mapToInt(Weapon::getFirePower).sum()));
		this.weapons = weapons;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return DEFAULT_COST + 
		this.getWeaponsCost() + 
		(int) (super.getMaximalSpeed() * 1000);
	}

	// The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		return weapons;
	}

	// Returns how much the weapons cost
	public int getWeaponsCost()
	{
		return weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
	}

	@Override
	public String toString()
	{
		return toString(this.getClass().getSimpleName(), this.getAnnualMaintenanceCost());
	}

	// for the subclasses
	public String toString(String shipType, int AnnualMaintenanceCost)
	{
		return shipType +
		"\n\t" + super.toString() +
		"\n\tAnnualMaintenanceCost=" + AnnualMaintenanceCost +
		"\n\tWeaponArray=" + weapons.toString();
	}
}
