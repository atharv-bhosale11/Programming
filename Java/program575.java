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

 // Load Database
    @SuppressWarnings("unchecked")
    private void loadDatabase()
    {
        File file = new File(FILE_NAME);

        if(!file.exists())
        {
            return;
        }

        try(ObjectInputStream input =
            new ObjectInputStream(new FileInputStream(FILE_NAME)))
        {
            students = (HashMap<Integer, Student>) input.readObject();
        }
        catch(IOException | ClassNotFoundException e)
        {
            System.out.println("Database loading failed: " + e.getMessage());
        }
    }
}

public class MiniDBMS
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Database db = new Database();

        int choice;

        do
        {
            System.out.println("\n===== MINI DATABASE SYSTEM =====");

            System.out.println("1. INSERT");
            System.out.println("2. SELECT ALL");
            System.out.println("3. SEARCH");
            System.out.println("4. UPDATE");
            System.out.println("5. DELETE");
            System.out.println("6. FILTER BY MARKS");
            System.out.println("0. EXIT");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    db.insert(new Student(id, name, marks));

                    break;

                case 2:

                    db.display();

                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    db.search(id);

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    marks = sc.nextDouble();

                    db.update(id, marks);

                    break;

                case 5:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    db.delete(id);

                    break;

                case 6:

                    System.out.print("Enter Minimum Marks: ");
                    marks = sc.nextDouble();

                    db.filter(marks);

                    break;

                case 0:

                    System.out.println("Database Closed!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        }while(choice != 0);

        sc.close(); 
    }
}
