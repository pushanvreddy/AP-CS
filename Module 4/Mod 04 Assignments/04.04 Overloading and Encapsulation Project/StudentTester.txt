/**
 * The main part of the code that uses students's scores and finds out the average
 *
 * Pushan Reddy Vutukur
 * October 26 2025
 */
public class StudentTester
{
    public static void main(String [] args)
    {
        Student s1 = new Student();
        s1.setName("Maddox");
        s1.setGrade1(88);
        s1.setGrade2(94);
        
        Student s2 = new Student("Andrew");
        s2.setGrade1(75);
        s2.setGrade2(82);
        
        Student s3 = new Student("Nadaraj", 93, 89);
        
        double avg1 = s1.calcAverage();
        double avg2 = s2.calcAverage();
        double avg3 = s3.calcAverage(93, 89);
        
        System.out.println("Student\tGrade1\tGrade2\tAverage");
        System.out.println("================================");
        System.out.println(s1.getName() + "\t" + s1.getGrade1() + "\t" + s1.getGrade2() + "\t" + avg1);
        System.out.println(s2.getName() + "\t" + s2.getGrade1() + "\t" + s2.getGrade2() + "\t" + avg2);
        System.out.println(s3.getName() + "\t" + s3.getGrade1() + "\t" + s3.getGrade2() + "\t" + avg3);
    }
}