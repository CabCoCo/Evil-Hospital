import java.util.HashMap;
import java.util.Stack;

/**
 * Décrivez votre classe Player ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class Player
{
    /**L'inventaire du joueur */
    private ItemList aInventory;
    
    /**Le poids max */
    private int aPoidsMax; 
    
    /**L'interface graphique */
    private UserInterface aGui;
   
    /**La pièce actuelle */
    private Room aCurrentRoom;
    
    /** le nombre de pas du joueur */
    private int aNbPas;
    
    /**Si cette condition n'est pas rempli quand le nombre de pas atteint la limite, le joueur à perdu. */
    private boolean aCondition;
    
    /**La pile des pièces traverser avec go (et dépilé avec back)*/
    private Stack<Room> aBackRooms;
    
    /**
     * Le constructeur par défaut.
     */
    public Player()
    {
        this.aInventory = new ItemList();
        this.aPoidsMax = 3;
        this.aBackRooms = new Stack<>();
        this.aNbPas = 0;
        this.aCondition = false;
    }
    /**
     * Initialise l'attribut aGui
     * @param pUserInterface un objet de la classe UserInterface.
     */
    public void setGui( final UserInterface pUserInterface )
    {
        this.aGui = pUserInterface;
    }
    /**
     * getter du nombre de pas du joueur.
     * @return le nombre de pas.
     */
    public int getNbPas()
    {
        return this.aNbPas;
    }
    /**
     * getter de la condition.
     * @return si la condition est rempli ou pas.
     */
    public boolean getCondition()
    {
        return this.aCondition;
    }
    /**
     * ajoute 1 au nombre de pas du joueur.
     */
    public void addNbPas()
    {
        this.aNbPas +=1;
    }
    /**
     * change la room actuel.
     * @param pRoom la Nouvelle Room.
     */
    public void setCurrentRoom(final Room pRoom)
    {
        this.aCurrentRoom = pRoom;
    }
    /**
     * getter de la currentRoom.
     * @return la Room
     */
    public Room getCurrentRoom()
    {
        return this.aCurrentRoom;
    }
    /**
     * Procédure qui consomme un item mange.
     * @param pItemName le nom de l'item à manger.
     */
    public void ItemMange(final String pItemName)
    {
        this.aInventory.removeItemList(pItemName);
    }
    /**
     * Procédure qui ajoute le poids donné en paramètre au poids max.
     * @param pAjout un entier a ajouter au poids max.
     */
    public void addPoidsMax(final int pAjout)
    {
        this.aPoidsMax += pAjout; 
    }
    /**
     * change de room dans le cas d'un go.
     * @param pNextRoom la nouvelle Room.
     */
    public void nextRoom(final Room pNextRoom)
    {
               this.aBackRooms.push(this.aCurrentRoom);
               if (pNextRoom != null){
                   this.aCurrentRoom = pNextRoom;
               }                                                         
    }
    /**
     * donne l'état de la pile.
     * @return un boolean valant false si la pile est vide et true sinon. 
     */
    public boolean backPossible()
    {
        return (!this.aBackRooms.isEmpty());
    }
    /**
     * dépile une fois la stack des backrooms quand on fait back
     * @return la Room dépilé.
     */
    public Room suppBackRoom()
    {
        return this.aBackRooms.pop();
    }
    /**
     * getter de l'inventaire.
     * @return l'inventaire du joueur.
     */
    public ItemList getInventory(){
        return this.aInventory;
    }
    /**
     * commande pour prendre un item et le mettre dans l'inventaire.
     * @param pItemName l'item à prendre.
     */
    public void take(final String pItemName)
    {
        if (!this.getCurrentRoom().getItems().hasItem(pItemName)){
            this.aGui.println("L'item n'existe pas dans cette pièce");
        }
        else{
            if((this.aInventory.getListPoids()+this.aCurrentRoom.getItems().getItem(pItemName).getPoids()) <= this.aPoidsMax ){
                this.getInventory().addItemList(this.getCurrentRoom().getItems().removeItemList(pItemName));;
                if (pItemName.equals("Clé")){
                    this.aCondition = true;
                }
            }
            else{
                this.aGui.println("Pas assez de place dans l'inventaire !");
            }
        }
    }
    /**
     * commande drop qui lache un item dans la pièce courante.
     * @param pItemName l'item à laché.
     */
    public void drop(final String pItemName)
    {
        if (!this.getInventory().hasItem(pItemName)){
            this.aGui.println("L'item n'existe pas dans ton inventaire\n");
        }
        else{
            this.getCurrentRoom().getItems().addItemList(this.getInventory().removeItemList(pItemName));
        }
    }
    /**
     * affiche l'inventaire du joueur.
     */
    public void affiche_inventaire()
    {
        this.aGui.println(this.aInventory.getItemsString());
    }
}