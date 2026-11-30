import java.util.HashMap;
import java.util.Set;
/**
 * Décrivez votre classe ItemList ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class ItemList
{
    /**La HashMap qui contient les items */
    private HashMap<String,Item> aMap;
    
    /**Le poids total de tout les items de cette Hashmap*/
    private int aPoids;
    
    /**
     * Le constructeur par défaut.
     */
    public ItemList()
    {
        this.aMap = new HashMap<>();
        this.aPoids = 0;
    }
    /**
     * ajoute un item à la hashmap.
     * @param pItem l'item à rajouter.
     */
    public void addItemList(final Item pItem){
        this.aMap.put(pItem.getNom(),pItem);
        this.aPoids+=pItem.getPoids();
    }
    /**
     * retire un item à la Hashmap.
     * @param pItemName le nom de l'item à retirer.
     * @return l'item retiré.
     */
    public Item removeItemList(final String pItemName){
        this.aPoids-=(getItem(pItemName).getPoids());
        return this.aMap.remove(pItemName);
    }
    /**
     * getter du poids total des items de la hashmap.
     * @return le poids total.
     */
    public int getListPoids()
    {
        return this.aPoids;
    }
    /**
     * vérifie si un item est contenue dans la hashmap.
     * @param pString le nom de l'item.
     * @return true si l'item est contenue dans la Hashmap et false sinon.
     */
    public boolean hasItem(final String pString)
    {
        return this.aMap.containsKey(pString);
    }
    /**
     * Cette fonction get donne une string décrivant un item unique par son 
     * nom, sa description et son poids.
     * @param pItem L'item en question.
     * @return une String décrivant l'objet.
     */
    public String getUnItemString(Item pItem)
    {
        return "\n"+"- "+pItem.getNom()+" : "+pItem.getDescriptionItem()+
            " Poids : "+pItem.getPoids();
    }
    /**
     * Cette fonction get donne une string décrivant les items de la pièces en
     * appelant getUnItemString() sur chacun d'eux.
     * @return La String décrivant les objets de la pièce.
     */
    public String getItemsString()
    {
        String vResult = "";
        Set<String> cles = this.aMap.keySet();
        int vAuMoinsUnItem = 0;
        for(String vUnItem : cles)
        {
            vAuMoinsUnItem = 1;
            vResult += this.getUnItemString(this.aMap.get(vUnItem));
        }
        if (vAuMoinsUnItem == 1)
        {
            return vResult+"\n Le poids total est :"+this.PoidsTotal();
        }
        return "Pas d'objets ici !";
    }
    /**
     * Renvoie le poids total des items de la hashmap.
     * @return le poids total un entier.
     */
    public int PoidsTotal()
    {
        Set<String> cles = this.aMap.keySet();
        int vPoidsTot = 0;
        for(String vUnItem : cles)
        {
            vPoidsTot += this.aMap.get(vUnItem).getPoids();
        }
        return vPoidsTot;
    }
    /**
     * récupère un item à partir de son nom.
     * @param pNameItem le nom de l'item.
     * @return l'item en question.
     */
        public Item getItem(final String pNameItem)
    {
        return this.aMap.get(pNameItem);    
    }
}