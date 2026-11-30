/**
 * La classe Item - Elle décrit les objets du jeu.
 */
public class Item
{
    /**Le nom de l'objet */
    private String aNom;
    
    /**La description de l'objet */
    private String aDescription;
    
    /**Le poids de l'objet */
    private int aPoids;
    
    /**
     * Le constructeur naturel
     * @param pNom Le nom de l'item.
     * @param pDescription La description de l'item.
     * @param pPoids Le poids de l'item.
     */
    public Item(final String pNom, final String pDescription, final int pPoids)
    {
        this.aNom = pNom;
        this.aDescription = pDescription;
        this.aPoids = pPoids;
    }
    /**
     * Fonction get de l'attribut aDescription.
     * @return l'attribut aDescription, la description de l'objet.
     */
    public String getDescriptionItem()
    {
        return this.aDescription;
    }
    /**
     * Fonction get de l'attribut aPoids.
     * @return l'attribut aPoids, le poids de l'objet.
     */
    public int getPoids()
    {
        return this.aPoids;
    }
    /**
     * Fonction get de l'attribut aNom.
     * @return l'attribut aNom, le nom de l'objet.
     */
    public String getNom()
    {
        return this.aNom;
    }

}