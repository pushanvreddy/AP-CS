/**
 * A program to carry on conversations with a human user.
 * Code adapted from work by the College Board.
 * 
 * You will be modifying this program in the Magpie Lab Part One (activities 1-3)
 * and Magpie Lab Part Two (activities 4-5) lessons.
 * You do not need to start over for each part or activity.
 *
 * Pushan Reddy Vutukur
 * November 4 2025
 *
 */
public class Magpie
{
    /**
     * Get a default greeting
     * @return a greeting
     */
    public String getGreeting()
    {
        return "Hello, let's talk. Type in \"Bye\" to end our chat.";
    }

    /**
     * Gives a response to a user statement
     * 
     * @param statement the user statement
     * @return a response based on the rules given
     */
    public String getResponse(String statement)
    {
        String response = "";
        response = getRandomResponse();

        if (statement.indexOf("") >= 0)
        {
            response = getRandomResponse();
        }
        else if (findPhrase(statement, "I want", 0) >= 0)
        {
            response = transformIWantStatement(statement);
        }
        else if (findPhrase(statement, "Would you like", 0) >= 0)
        {
            response = transformWouldYouLikeStatement(statement);
        }
        else if (findPhrase(statement, "I dislike", 0) >= 0)
        {
            response = transformIDislikeStatement(statement);
        }
        else if (findPhrase(statement, "I", 0) >= 0 && findPhrase(statement, "you", 0) > findPhrase(statement, "I", 0))
        {
            response = transformISomethingYouStatement(statement);
        }
        else if (statement.indexOf("math") >= 0)
        {
            response = "Sure, I can help you with Math. Please state what aspect you need help with. (Algebra, Geometry, Calculus, etc)";
        }
        else if (statement.indexOf("science") >= 0)
        {
            response = "Sure, I can help you with Science. Please state what aspect you need help with. (Biology, Physics, Chemistry)";
        }
        else if (statement.toLowerCase().contains("what are you going to do after school"))
        {
            response = transformAfterSchoolQuestion(statement);
        }
        else if (statement.indexOf("golf") >= 0)
        {
            response = "Golf is a wonderful sport. Do you want me to give you the top 10 best courses in Florida?";
        }
        else
        {
            String classList = "Math,Science,English,History"; // single comma-separated string
            String[] classes = classList.split(","); // split into array

            for (String c : classes)
            {
                if (statement.toLowerCase().contains(c.toLowerCase()))
                {
                    response = "Oh, you're interested in " + c + "? Tell me more!";
                    break;
                }
            }       
        }

        if (response.equals(""))
        {
            response = getRandomResponse();
        }

        return response;
    }

    /**
     * Pick a default response to use if nothing else fits.
     * @return a non-committal string
     */
    private String getRandomResponse()
    {
        String[] responses = 
        {
            "Interesting.",
            "Okay.",
            "I haven't heard that one before.",
            "What else could you tell me about that?",
            "Where did you hear that?",
            "Please, go on."
        };

        int whichResponse = (int)(Math.random() * responses.length);
        return responses[whichResponse];
    }

    /**
     * Search for one word in phrase. The search is not case
     * sensitive. This method will check that the given goal
     * is not a substring of a longer string (so, for
     * example, "I know" does not contain "no").
     */
    private int findPhrase(String statement, String goal, int startPos)
    {
        String phrase = statement.trim().toLowerCase();
        goal = goal.toLowerCase();

        int position = phrase.indexOf(goal, startPos);

        while (position >= 0)
        {
            String before = " ", after = " ";
            if (position > 0)
            {
                before = phrase.substring(position - 1, position);
            }
            if (position + goal.length() < phrase.length())
            {
                after = phrase.substring(position + goal.length(),
                        position + goal.length() + 1);
            }

            if (((before.compareTo("a") < 0) || (before.compareTo("z") > 0))
                && ((after.compareTo("a") < 0) || (after.compareTo("z") > 0)))
            {
                return position;
            }

            position = phrase.indexOf(goal, position + 1);
        }
        return -1;
    }

    /**
     * Take a statement with "I want ." and transform it 
     * into "I would like , too!"
     */
    private String transformIWantStatement(String statement)
    {
        statement = statement.trim();
        int position = findPhrase(statement, "I want", 0);
        String remainingStatement = statement.substring(position + 6).trim();
        return "I would also like" + remainingStatement + " too.";
    }

    /**
     * Take a statement with "Would you like to  with me?" 
     * and transform it into 
     * "When would you like me to  with you?"
     */
    private String transformWouldYouLikeStatement(String statement)
    {
        statement = statement.trim();
        int position1 = findPhrase(statement, "Would you like to", 0);
        int position2 = findPhrase(statement, "with me", 0);
        String remainingStatement =
            statement.substring(position1 + 17, position2).trim();
        return "When would you like me to " + remainingStatement + " with you?";
    }

    /**
     * Take a statement with "I dislike ." and transform 
     * it into "You said, 'I dislike '? What do you dislike 
     * about it?"
     */
    private String transformIDislikeStatement(String statement)
    {
        statement = statement.trim();
        int position = findPhrase(statement, "I dislike", 0);
        String remainingStatement = statement.substring(position + 9).trim();

        return "You said I dislike " + remainingStatement + ". What do you dislike about it?";
    }

    /**
     * Take a statement with "I <something> you" and transform 
     * it into "Why do you <something> me?"
     */
    private String transformISomethingYouStatement(String statement)
    {
        statement = statement.trim();
        int position = statement.toLowerCase().indexOf("i ");
        int position2 = statement.toLowerCase().indexOf(" you");
        if (position >= 0 && position2 > position)
        {
            String remainingStatement = statement.substring(position + 2, position2).trim();
            return "Why do you " + remainingStatement + " me?";
        }
        return getRandomResponse();
    }

    /**
     * Responds to a common school-related question about after-school plans
     */
    private String transformAfterSchoolQuestion(String statement)
    {
        return "That's an interesting question! What are your plans after school?";
    }
}