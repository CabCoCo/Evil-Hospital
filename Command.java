 
/**
 * Classe Command - une commande du jeu d'aventure.
 *
 * @author Devouassoux Armand
 */
public class Command
{
    /**Premier mot de la commande*/
    private String aCommandWord;
    /**Second mot de la commande */
    private String aSecondWord;
    
    /**
     * Initialise un objet de type Command
     * @param pCommandWord Le premier mot de la commande
     * @param pSecondWord Le second mot de la commande
     */
    public Command(final String pCommandWord,final String pSecondWord)
    {
        this.aCommandWord = pCommandWord;
        this.aSecondWord = pSecondWord;
    }
    /**
     * Accesseur au premier mot de la commande.
     * @return le premier mot de la commande.
     */
    public String getCommandWord()
    {
        return this.aCommandWord;
    }
    /**
     * Accesseur au second mot de la commande
     * @return le deuxième mot de la commande.
     */
    public String getSecondWord()
    {
        return this.aSecondWord;
    }
    /**
     * Dit s'il existe un deuxieme mot.
     * @return true s'il existe un deuxieme mot à la commande, faux sinon.
     */
    public boolean hasSecondWord()
    {
        return this.aSecondWord != null;
    }
    /**
     * Dit si le mot est connue ou non.
     * @return true si le mot est connue, faux sinon.
     */
    public boolean isUnknown()
    {
        return this.aCommandWord == null;
    }
} // Command
