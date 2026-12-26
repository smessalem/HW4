package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MyAbstractCrewMember other = (MyAbstractCrewMember) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}