package org.amusement;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "STAFF")
public class Staff {
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "BIRTH_DATE", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "SALARY")
    private int salary;

    public static int MINIMUM_WAGE = 3000;

    public Staff(){

    }

    public Staff(String name, LocalDate dateOfBirth, int salary) {
        setName(name);
        setDateOfBirth(dateOfBirth);
        setSalary(salary);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        int currentYear = LocalDate.now().getYear();
        if (currentYear < dateOfBirth.getYear()){
            throw new IllegalArgumentException("Birth of year cannot be bigger than current year");
        }
        this.dateOfBirth = dateOfBirth;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if (salary < MINIMUM_WAGE){
            throw new IllegalArgumentException("salary cannot be lower than minimum wage");
        }
        this.salary = salary;
    }


}



