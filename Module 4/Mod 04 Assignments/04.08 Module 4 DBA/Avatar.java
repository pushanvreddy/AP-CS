
/**
 * Implementing constructor and methods for Avatar
 *
 * Pushan Reddy Vutukur
 * November 7 2025
 */
public class Avatar 
{
    private String name;
    private int level;

    public Avatar(String aName, int aLevel) 
    {
        name = aName;
        if (aLevel >= 0) 
        {
            level = aLevel;
        } 
        else 
        {
            level = 0;
        }
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String newName) 
    {
        name = newName;
    }

    public int getLevel() 
    {
        return level;
    }

    public void newLevel(int change) 
    {
        level += change;
        if (level < 0) 
        {
            level = 0;
        }
    }
}