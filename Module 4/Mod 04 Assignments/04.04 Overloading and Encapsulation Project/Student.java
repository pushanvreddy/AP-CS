/**
 * The overloading and the encapsulation portion of the code
 *
 * Pushan Reddy Vutukur  
 * October 26 2025
 */
 
public class Student
{
   private String myName;
   private int myGrade1;
   private int myGrade2;   
   
   public Student()
   {
       myName = "";
       myGrade1 = 0;
       myGrade2 = 0;
   }
   
   public Student(String name)
   {
       myName = name;
       myGrade1 = 0;
       myGrade2 = 0;
   }
   
   public Student(String name, int grade1, int grade2)
   {
       myName = name;
       myGrade1 = grade1;
       myGrade2 = grade2;
   }
   
   public String getName()
   {
       return myName;
   }
   
   public int getGrade1()
   {
       return myGrade1;
   }
   
   public int getGrade2()
   {
       return myGrade2;
   }
   
   public void setName(String name)
   {
        myName = name;
   }
   
   public void setGrade1(int grade1)
   {
       myGrade1 = grade1;
   }
   
   public void setGrade2(int grade2)
   {
       myGrade2 = grade2;
   }
   
   public double calcAverage()
   {
       return (myGrade1 + myGrade2) / 2.0;
   }
   
   public double calcAverage(int grade1, int grade2)
   {
       return (grade1 + grade2) / 2.0;
   }
}