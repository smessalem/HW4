package il.ac.tau.cs.software1.starfleet.model;

abstract class MyAbstractCrewMember implements CrewMember {
    private String name;
    private int age;
    private int YearsInService;

    public MyAbstractCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.YearsInService = yearsInService;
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
        return YearsInService;
    }
}