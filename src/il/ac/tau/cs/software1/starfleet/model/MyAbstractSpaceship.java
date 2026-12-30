package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class MyAbstractSpaceship implements Spaceship{
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers; 
    private int firePower;
    static final int BASIC_FIREPOWER = 10;

    public MyAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int firePower)
    {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
        this.firePower = firePower;
    }

    @Override
    public String getName()
    {
        return name;
    }

    @Override
    public int getCommissionYear()
    {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed()
    {
        return maximalSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers()
    {
        return crewMembers;
    }

    @Override
	public int getFirePower() {
		
        return firePower;
	}

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Spaceship && ((Spaceship) obj).getName().equals(getName()); 
    }

    @Override
    public int hashCode() {
        return getName().hashCode();
    }

    @Override
    public String toString()
    {
        return "Name=" + getName() + 
        "\nCommissionYear=" + getCommissionYear() + 
        "\nMaximalSpeed=" + getMaximalSpeed() +
        "\nFirePower=" + getFirePower() +
        "\nCrewMembers=" + getCrewMembers().size();
    }
    
}