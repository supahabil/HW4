package il.ac.tau.cs.software1.starfleet.model;

public abstract class MyAbstractCrewMember implements CrewMember {
    private String name;
    private int age;
    private int yearsInService;


    public MyAbstractCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
    }
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof CrewMember && ((CrewMember) obj).getName().equals(getName()); 
    }

    @Override
    public int hashCode() {
        return getName().hashCode();
    }
}
