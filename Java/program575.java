import java.util.*;
import java.io.*;

class Student implements Serializable
{
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    double marks;

    Student(int id, String name, double marks)
    {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString()
    {
        return "ID: " + id +
               " | Name: " + name +
               " | Marks: " + marks;
    }
}

class Database
{
    private HashMap<Integer, Student> students = new HashMap<>();

    private final String FILE_NAME = "database.dat";

    Database()
    {
        loadDatabase();
    }

    // Insert Student
    public void insert(Student student)
    {
        if(students.containsKey(student.id))
        {
            System.out.println("Error: Student ID already exists!");
            return;
        }

        students.put(student.id, student);

        saveDatabase();

        System.out.println("Record inserted successfully!");
    }

    // Display All Students
    public void display()
    {
        if(students.isEmpty())
        {
            System.out.println("Database is empty!");
            return;
        }

        for(Student student : students.values())
        {
            System.out.println(student);
        }
    }

    // Search Student
    public void search(int id)
    {
        Student student = students.get(id);

        if(student != null)
        {
            System.out.println(student);
        }
        else
        {
            System.out.println("Student not found!");
        }
    }
 // Update Student
    public void update(int id, double marks)
    {
        Student student = students.get(id);

        if(student != null)
        {
            student.marks = marks;

            saveDatabase();

            System.out.println("Record updated successfully!");
        }
        else
        {
            System.out.println("Student not found!");
        }
    }

    // Delete Student
    public void delete(int id)
    {
        if(students.remove(id) != null)
        {
            saveDatabase();

            System.out.println("Record deleted successfully!");
        }
        else
        {
            System.out.println("Student not found!");
        }
    }

    // Search Students by Marks
    public void filter(double marks)
    {
        boolean found = false;

        for(Student student : students.values())
        {
            if(student.marks > marks)
            {
                System.out.println(student);
                found = true;
            }
        }

        if(!found)
        {
            System.out.println("No matching records!");
        }
    }

    // Save Database
    private void saveDatabase()
    {
        try(ObjectOutputStream output =
            new ObjectOutputStream(new FileOutputStream(FILE_NAME)))
        {
            output.writeObject(students);
        }
        catch(IOException e)
        {
            System.out.println("Database saving failed: " + e.getMessage());
        }
    }
