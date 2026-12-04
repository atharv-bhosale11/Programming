class InvalidAgeException extends Exception
{
    public InvalidAgeException(String message)
    {
        super(message);
    }
}
 
class Registration
{
    public void checkAge(int age) throws InvalidAgeException
    {
        if(age < 18)
        {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("Registration Successful!");
    }
}

class Program1
{
    public static void main(String args[])
    {
        Registration obj = new Registration();

        try
        {
            obj.checkAge(20);
        }
        catch(InvalidAgeException e)
        {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
