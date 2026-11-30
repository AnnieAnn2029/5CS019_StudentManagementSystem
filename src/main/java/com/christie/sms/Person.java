package com.christie.sms;

/**
 * Abstract superclass representing a general person in the school system.
 * Provides shared attributes and enforces a details summary in subclasses.
 */
public abstract class Person {
    private int id;
    private String name;
    private String surname;

    /**
     * Creates a new Person with an ID, first name, and surname.
     * 
     * @param id      unique identifier
     * @param name    first name
     * @param surname last name
     */
    public Person(int id, String name, String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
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
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Returns a formatted summary of the person's details.
     * 
     * @return formatted details string
     */
    public abstract String getDetails();
}
