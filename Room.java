import java.util.HashMap;
import java.util.Set;
/**
 * Classe Room - On implémente les fonctionnalités des pièces du jeu.
 *
 * @author Devouassoux Armand
 * @version 10.22.2025
 */

public class Room
{
    /**La description de la pièce */
    private String aDescription;
    
    /**Une hashmap associant une sortie à une pièce */
    private HashMap<String, Room> exits;
    
    /**Le nom de l'image représentant la pièce */
    private String aImageName;
    
    /**La Hashmap liant le nom de l'item à l'item */
    private ItemList aItems;
    /**
     * Créé une instance de type Room.
     * @param pDescription  la Description de la pièce.
     * @param pImage Ce qui va servir de nom a l'image.
     */
    public Room(final String pDescription, final String pImage)
    {
        this.aDescription = pDescription;
        this.exits = new HashMap<String, Room>();
        this.aImageName = pImage;
        this.aItems = new ItemList();
    }
    /**
     * Acesseur de l'attribut aItems.
     * @return L'attribut aItems.
     */
    public ItemList getItems()
    {
        return this.aItems;
    }
    /**
     * Associe une direction à une pièce dans la HashMap de la pièce courante
     * @param pDirection la direction à prendre pour aller dans la pièce 
     * en argument
     * @param pNeighbor la pièce qui est accessible depuis la dite direction.
     */
    public void setExit(String pDirection, Room pNeighbor)
    {
        this.exits.put(pDirection, pNeighbor);
    }
    /**
     * Permet de donné la pièce de sortie en fonction du paramètre pDirection.
     * @param pDirection la direction en entrée.
     * @return La pièce de sortie selon la direction en argument.
     */
    public Room getExit(final String pDirection)
    {
        return this.exits.get(pDirection);
    }
    /**
     * Cette fonction donne toute les sorties possible depuis la
     * pièce courante.
     * @return la chaine de caractère de toute les sorties possible depuis la
     * pièce courante.
     */
    public String getExitString()
    {
        String vResult = "";
        Set<String> cles = this.exits.keySet();
        for( String vUneDirection : cles){
            vResult+=vUneDirection+" ";
        }
        return vResult;
    }
    /**
     * Accesseur de la description de la pièce.
     * @return la chaine de caractère correspondant à la description 
     * de la pièce avec les items.
     */
    public String getLongDescription()
    {
        return " Vous êtes "+ this.aDescription + ".\n"+"Sorties : "+this.getExitString()+"\n"+
        "Les objets dans cette pièce sont : "+this.aItems.getItemsString();
    }
    /**
     * Accesseur du nom de l'image.
     * @return le nom de l'image correspondant à la pièce courante.
     */
    public String getImageName()
    {
        return this.aImageName;
    }
    /**
     * rajoute un item à la pièce courante.
     * @param pItem L'item à rajouté.
     */
    public void addItem(final Item pItem)
    {
        this.aItems.addItemList(pItem);
    }
    /**
     * enlève l'item pris en paramètre de la Room.
     * @param pItem l'item à enlever.
     */
    public void removeItem(final Item pItem)
    {
        this.aItems.removeItemList(pItem.getNom());
    }
} // Room
