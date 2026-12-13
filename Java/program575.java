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

