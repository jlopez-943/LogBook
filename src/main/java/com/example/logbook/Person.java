package com.example.logbook;

import java.io.Serializable;
import java.util.LinkedHashMap;

public class Person implements Serializable
{
    private String firstName;
    private String lastName;

    private int age;
    private int known;
    private String logDay;
    private String meetDay;
    private String birthday;

    private final LinkedHashMap<String, String> categories;

    private String note;

    public Person()
    {
        categories = new LinkedHashMap<>();
    }

    public String getFirst() { return this.firstName; }
    public String getLast() { return this.lastName; }

    public int getAge() { return age; }
    public int getKnown() { return known; }
    public String getLogDate() { return logDay; }
    public String getMeetDate() { return meetDay; }
    public String getBirthday() { return birthday; }

    public String getNote() { return note; }

    public LinkedHashMap<String, String> getCategories() { return categories; }

    public void setFirst(String first) { firstName = first; }
    public void setLast(String last) { lastName = last; }

    public void setAge(int age) { this.age = age; }
    public void setKnown(int known) {this.known = known;}
    public void setLogDate(String logDay) { this.logDay = logDay; }
    public void setMeetDate(String meetDay) { this.meetDay = meetDay; }
    public void setBirthday(String birthday) { this.birthday = birthday; }
    public void setNote(String note) { this.note = note; }

    public void addCategory(String category, String value) { categories.put(category, value); }
    public String removeCategory(String category) { return categories.remove(category); }

    public String toString() { return firstName + "-" + lastName;}
}
