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
