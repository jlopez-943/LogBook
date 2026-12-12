package com.example.logbook;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.util.ArrayList;

public class LogData
{
    private static ArrayList<Person> personList;
    private final static File SAVEFILE = new File("saveFile.txt");

    public static ArrayList<Person> getList()
    {
        return personList;
    }

    public static void saveList() throws IOException
    {
        ObjectOutputStream save = new ObjectOutputStream(Files.newOutputStream(SAVEFILE.toPath()));
        save.writeObject(personList);
    }

    public static void loadList() throws IOException, ClassNotFoundException
    {
        if (Files.size(SAVEFILE.toPath()) > 0)
        {
            ObjectInputStream load = new ObjectInputStream(Files.newInputStream(SAVEFILE.toPath()));
            personList = (ArrayList<Person>) load.readObject();
        }
        else { personList = new ArrayList<>(); }
        personList.trimToSize();
    }

    public static void add(Person p) {  personList.add(p); }

    public static void delete(Person person) throws IOException
    {
        System.out.println("Before Deletion: " + personList);
        personList.remove(person);
        saveList();
        System.out.println("\nAfter Deletion: " + personList);
    }
}