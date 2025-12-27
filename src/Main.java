import model.Student;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main
{
    public static void main(String[] args) throws IOException {

        //create object
        Student student = new Student();

        //input info
        System.out.println("Input student information:");

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("First Name: ");
        String firstName = br.readLine();
        student.setFirstName(firstName);

        System.out.print("Last Name: ");
        String lastName = br.readLine();
        student.setLastName(lastName);

        System.out.print("Average Score: ");
        int averageScore = Integer.parseInt(br.readLine());
        student.setAverageScore(averageScore);

        //display
        student.display();

        //canGraduate
        student.canGraduate();

        //classify
        student.classify();
    }
}