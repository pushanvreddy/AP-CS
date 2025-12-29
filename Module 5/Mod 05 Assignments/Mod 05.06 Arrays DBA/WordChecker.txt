
/**
 * Determine if the array contains the same number of words as a specified phrase by sending a count validation. 
 *
 * Pushan Reddy Vutukur
 * December 16 2025
 */
public class WordChecker
{
    // instance variable myWords contains an array of String values storing the words from the phrase - where each element is a single word.
    // The instance variable myNumWords is a count validation to confirm the number of words found in the phrase.
    // The instance variable myTargetWord contains a target word is to be located in the array
    // The constructor accepts a String array with the words, an int representing the number of words in the phrase and a String representing the target word.
    // There may be other instance variables, constructors and methods not shown
    private String [] myWords;
    private int myNumWords;
    private String myTargetWord;
    public WordChecker(String [] words, int numWords, String targetWord)
    {
        myWords = words;
        myNumWords = numWords;
        myTargetWord = targetWord;
    }
    public boolean isWithin()
    {
        // to be implemented in Part A
        for (int i = 0; i < myWords.length; i++)
        {
            if (myWords[i].equals(myTargetWord))
            {
                 return true;
            }
        }
        return false;
    }
    public boolean sameNumber()
    {
        // to be implemented in Part B
        if (myWords.length == myNumWords)
        {
            return true;
        }
        return false;
    }
    public int totalChar()
    {
        // to be implemented in Part C
        int total = 0;

        for (int i = 0; i < myWords.length; i++)
        {
            total += myWords[i].length();
        }

        return total;
    }
}