@FunctionalInterface
interface Calculator
{
    int operation(int a, int b);
}

class Program2
{ 
    public static void main(String args[])
    {
        Calculator addition = (a, b) -> a + b;

        Calculator subtraction = (a, b) -> a - b;

        Calculator multiplication = (a, b) -> a * b;

        Calculator division = (a, b) -> a / b;

        System.out.println("Addition: " + addition.operation(20, 10));

        System.out.println("Subtraction: " + subtraction.operation(20, 10));

        System.out.println("Multiplication: " + multiplication.operation(20, 10));

        System.out.println("Division: " + division.operation(20, 10));
    }
}
