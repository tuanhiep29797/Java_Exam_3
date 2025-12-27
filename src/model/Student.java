package model;

public class Student
{
    //create states
    String firstName;
    String lastName;
    double averageScore;

    //setter
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public void setAverageScore(double averageScore)
    {
        this.averageScore = averageScore;
    }

    //method display
    public void display()
    {
        System.out.println("Student's infomation:");
        System.out.println("First Name: " + this.firstName);
        System.out.println("Last Name: " + this.lastName);
        System.out.println("Average Score: " + this.averageScore);
    }

    //method canGraduate
    public void canGraduate()
    {
        if (this.averageScore > 5)
        {
            System.out.println("Student can graduate!");
        }
        else
        {
            System.out.println("Student can't graduate!");
        }
    }

    //method classify
    public void classify()
    {
        int avg = (int) Math.round(averageScore);
        System.out.print("Student's Classify: ");
        switch (avg)
        {
            case 9, 10:
                System.out.println("EXCEPTIONAL.");
                break;
            case 8:
                System.out.println("GOOD.");
                break;
            case 7, 6:
                System.out.println("FAIRS.");
                break;
            case 5:
                System.out.println("AVERAGE.");
                break;
            default:
                System.out.println("UNGRADUATE.");
                break;
        }
    }
}
