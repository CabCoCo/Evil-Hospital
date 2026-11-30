import java.util.Stack;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * Classe Game - le moteur du jeu d'aventure.
 *
 * @author Devouassoux Armand
 */
public class GameEngine
{
    
    /**Le Parser */
    private Parser aParser;
    
    /**L'interface graphique*/
    private UserInterface aGui;
    
    /**Le joueur */
    private Player aPlayer;
    /**
     * instancie un objet de type Game
     */
    public GameEngine()
    {
        this.aPlayer = new Player();
        this.createRooms();
        this.aParser = new Parser();
    }
    /**
     * Initialise l'attribut aGui et affiche le message d'accueil.
     * @param pUserInterface un objet de la classe UserInterface.
     */
    public void setGUI( final UserInterface pUserInterface )
    {
        this.aGui = pUserInterface;
        this.aPlayer.setGui(aGui);
        this.printWelcome();
    }
    /**
     * la procédure qui va lancer le début de la partie et qui va prendre
     * les entrées clavier jusqu'a ce que la partie soit arrêté.
     */

    /**
     * cette procédure renvoie un affichage quand la commande help sera faite. 
     */
    private void printHelp()
    {
        this.aGui.println("Vous errer dans l'Hopital de Silent Town à la recherche de Laura.");
        this.aGui.println("");
        this.aGui.println("Your command words are:");
        this.aGui.println(this.aParser.getCommandString());
    }
    /**
     * si un deuxieme mot est présent après quit, un affichage est effectué.
     * @param pCommande est la commande donné par l'utilisateur.
     * @return un boolean suivant si la commande à un deuxième mot.
     */
    private boolean quit(final Command pCommande)
    {
        if (pCommande.hasSecondWord())
        {
            System.out.println("Quit what ?");
            return false;
        }
        return true;
    }
    /**
     * Given a command, process (that is: execute) the command.
     * If this command ends the game, true is returned, otherwise false is
     * returned.
     * @param pCommandLine La ligne de commande pour laquelle il va falloir 
     * appeler une méthode correspondant à une action du jeu.
     */
    public void interpretCommand( final String pCommandLine ) 
    {
        this.aGui.println( "> " + pCommandLine );
        Command vCommand = this.aParser.getCommand( pCommandLine );

        if ( vCommand.isUnknown() ) {
            this.aGui.println( "I don't know what you mean..." );
            return;
        }

        String vCommandWord = vCommand.getCommandWord();
        if ( vCommandWord.equals( "help" ) )
            this.printHelp();
        else if ( vCommandWord.equals( "go" ) ){
            if (!this.Perdu()){
                this.goRoom( vCommand );}
        }
        else if ( vCommandWord.equals( "quit" ) ) {
            if ( vCommand.hasSecondWord() )
                this.aGui.println( "Quit what?" );
            else
                this.endGame();
        }
        else if(vCommandWord.equals( "look" )){
            this.look(vCommand);
        }
        else if(vCommandWord.equals( "eat" )){
            if (!vCommand.hasSecondWord() )
                this.aGui.println( "eat what?" );
            else
                this.eat(vCommand);
        }
        else if(vCommandWord.equals("back")){
            if (vCommand.hasSecondWord()){
                this.aGui.println("back quoi ?");
            
            }
            else{
                if (!this.Perdu()){
                    this.back();
                }
            }
        }
        else if(vCommandWord.equals("test")){
            if (!vCommand.hasSecondWord()){
                this.aGui.println("test quel fichier ?");
            }
            else{
                this.test(vCommand.getSecondWord());
            }
        }
        else if(vCommandWord.equals("take")){
            if (!vCommand.hasSecondWord()){
                this.aGui.println("take quoi ?");
            }
            else{
                this.aPlayer.take(vCommand.getSecondWord());
            }
        }
        else if(vCommandWord.equals("drop")){
            if (!vCommand.hasSecondWord()){
                this.aGui.println("drop quoi ?");
            }
            else{
                this.aPlayer.drop(vCommand.getSecondWord());
            }
        }
        else if (vCommandWord.equals("items")){
            if (vCommand.hasSecondWord()){
                this.aGui.println("items quoi ?");
            }
            else{
                this.items();
            }
        }
    }
    /**
     * Créé toutes les Room et met les sorties adéquates. La carte du jeu 
     * est initialisé ici.
     */
    private void createRooms()
    {   
        // déclaration
        Room vDehors = new Room("Devant l'hôpital","Images/dehors.png");
        Room vEntree = new Room("Dans le hall d'entrée de l'hôpital","Images/hall_dentre.png");
        Room vCouloirEst = new Room("Dans le couloir Est","Images/couloir_est.png");
        Room vJardin = new Room("Dans le jardin de l'hôpital","Images/jardin.png");
        Room vPiscine = new Room("Au bord de la piscine","Images/piscine.png");
        Room vPharmacie = new Room("Dans la pharmacie de l'hôpital","Images/pharmacie.png");
        Room vCouloirOuest = new Room("Dans le couloir West","Images/couloir_ouest.png");
        Room vSalleReunion = new Room("Dans la salle de réunion","Images/radiologie.png");
        Room vBureauDirecteur = new Room("Dans le bureau du directeur","Images/bureau_directeur.png");
        Room vCafet = new Room("Cafétéria","Images/caffeteria.png");
        Room vReceptionRoom = new Room("Salle de Récéption","Images/salle_de_reception.png");
        Room vSalleDoc = new Room("Salle des archives","Images/archive.png");
        Room vCouloirNord = new Room("Dans le couloir Nord","Images/couloir_nord.png");
        Room vChambre1 = new Room("Dans la chambre 001","Images/chambre_1.png");
        Room vChambre2 = new Room("Dans la Chambre 002","Images/chambre_2.png");
        Room vChambre3 = new Room("Dans la chambre 003","Images/chambre_3.png");
        
        //création des items
        Item vPlanteVerte = new Item("PlanteVerte","Manger cette plante vous soigne",1);
        Item vRadio = new Item("Radio","Permet de communiquer avec votre escouade à condition d'avoir des piles...",3);
        Item vPiles = new Item("Piles","Source d'énergie pour la radio",2);
        Item vMunitions = new Item("Munitions","Permettent à Rebecca de recharger son pistolet",2);
        Item vPhoto = new Item("Photo","Une photo de Laura... A quoi peut-elle bien servir ?",1);
        Item vCle = new Item("Clé","Cela doit ouvrir une porte... mais laquelle ?",1);
        // items dans les rooms
        vEntree.addItem(vPlanteVerte);
        vEntree.addItem(vRadio);
        vSalleReunion.addItem(vPhoto);
        vChambre3.addItem(vPiles);
        vPiscine.addItem(vMunitions);
        vSalleDoc.addItem(vCle);
        // réseau / sorties
        vDehors.setExit("Up",vEntree);
        vEntree.setExit("North",vReceptionRoom);
        vEntree.setExit("Down",vDehors);
        vEntree.setExit("East",vCouloirEst);
        vEntree.setExit("West",vCouloirOuest);
        vCouloirEst.setExit("South",vPharmacie);
        vCouloirEst.setExit("Down",vJardin);
        vCouloirEst.setExit("West",vEntree);
        vJardin.setExit("North",vPiscine);
        vJardin.setExit("Up",vCouloirEst);
        vPiscine.setExit("South",vJardin);
        vPharmacie.setExit("North",vCouloirEst);
        vCouloirOuest.setExit("North",vCafet);
        vCouloirOuest.setExit("South",vSalleReunion);
        vCouloirOuest.setExit("East",vEntree);
        vCouloirOuest.setExit("West",vBureauDirecteur);
        vSalleReunion.setExit("North",vCouloirOuest);
        vBureauDirecteur.setExit("East",vCouloirOuest);
        vPiscine.setExit("South",vJardin);
        vCafet.setExit("South",vCouloirOuest);
        vReceptionRoom.setExit("Up",vCouloirNord);
        vReceptionRoom.setExit("South",vEntree);
        vReceptionRoom.setExit("East",vSalleDoc);
        vSalleDoc.setExit("West",vReceptionRoom);
        vCouloirNord.setExit("North",vChambre1);
        vCouloirNord.setExit("Down",vReceptionRoom);
        vCouloirNord.setExit("East",vChambre2);
        vCouloirNord.setExit("West",vChambre3);
        vChambre1.setExit("South",vCouloirNord);
        vChambre2.setExit("West",vCouloirNord);
        vChambre3.setExit("East",vCouloirNord);
        // salle de début
        this.aPlayer.setCurrentRoom(vDehors);
    }
    /** 
     * Try to go to one direction. If there is an exit, enter the new
     * room, otherwise print an error message.
     * @param pCommand La commande contenant "go" suivi soit  de rien soit
     * d'un second mot.
     */
    private void goRoom( final Command pCommand ) 
    {
        if ( ! pCommand.hasSecondWord() ) {
            // if there is no second word, we don't know where to go...
            this.aGui.println( "Go where?" );
            return;
        }

        String vDirection = pCommand.getSecondWord();

        // Try to leave current room.
        Room vNextRoom = this.aPlayer.getCurrentRoom().getExit( vDirection );
        this.aPlayer.nextRoom(vNextRoom);
        if ( vNextRoom == null )
            this.aGui.println( "There is no door!" );
        else {
            this.printLocationInfo();
            this.aPlayer.addNbPas();
        }
    }
    /**
     * C'est l'affichage de base quand la partie démarre.
     */
    private void printWelcome()
    {
        this.aGui.print( "\n" );
        this.aGui.println( "Vous avez lancé le jeu Evil Hospital." );
        this.aGui.println( "Bienvenue à Silent Town !" );
        this.aGui.println("Taper 'help' si vous avez besoin d'aide." );
        this.aGui.print( "\n" );
        this.aGui.println( this.aPlayer.getCurrentRoom().getLongDescription() );
        if ( this.aPlayer.getCurrentRoom().getImageName() != null ){
            this.aGui.showImage( this.aPlayer.getCurrentRoom().getImageName() );
        }
    }
    /**
     * Cette procédure affiche les sorties possibles depuis la pièce actuelle.
     * @param pCommand la commande composé de "look" et potentiellement d'un
     * second mot.
     */
    private void look(final Command pCommand)
    {
        if ( ! pCommand.hasSecondWord() ){
            this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
            return;
        }
        // if (this.aPlayer.getCurrentRoom().getItems().containsKey(pCommand.getSecondWord())){
            // if (this.aPlayer.getCurrentRoom().getItems().get(pCommand.getSecondWord()).getNom().equals(pCommand.getSecondWord()))
            // {
                // this.aGui.println(this.aPlayer.getCurrentRoom().getUnItemString(this.aPlayer.getCurrentRoom().getItems().get(pCommand.getSecondWord())));
                // return;
            // }
        // }
        this.aGui.println("Cet objet n'est pas dans la pièce");
    }
    /**
     * Affiche les informations sur le lieu actuelle 
     * (comme l'image ou la description de la pièce).
     */
    private void printLocationInfo()
    {
        this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
        if (this.aPlayer.getCurrentRoom().getImageName() != null){
            this.aGui.showImage( this.aPlayer.getCurrentRoom().getImageName() );
        };
    }
    /**
     * Affiche une String qui indique que le joueur a mangé et n'a plus faim.
     * @param pCommand la commande.
     */
    private void eat(final Command pCommand)
    {
        String vAliment = pCommand.getSecondWord();
        if (vAliment.equals("PlanteVerte"))
        {
            this.aPlayer.addPoidsMax(2);
            this.aPlayer.ItemMange(vAliment);
            this.aGui.println("tu as mangé l'aliment.");
            return;
        }
        this.aGui.println("Tu ne peux pas manger cela.\n");
    }
    /**
     * Envoie le joueur dans la dernière pièce dépilé par aStackBackRoom.
     */
    private void back()
    {
        if (!this.aPlayer.backPossible()){
            this.aGui.println("Tu n'as pas encore avancé.\n");
            return;
        }
        this.aPlayer.setCurrentRoom(this.aPlayer.suppBackRoom());
        this.printLocationInfo();
        this.aPlayer.addNbPas();
    }
    /**
     * affiche l'inventaire du joueur.
     */
    private void items()
    {
        this.aPlayer.affiche_inventaire();
    }
    /**
     * Lit le fichier prit en paramètre s'il existe dans le fichier courant et fait
     * les commandes lues lignes par lignes, sinon affiche un message d'erreur.
     * @param pNomFichier le nom du fichier à lire sans l'extension .txt. 
     */
    private void test(final String pNomFichier)
    {
        Scanner vSc;
        try { // pour "essayer" les instructions suivantes :
            vSc = new Scanner( new File( pNomFichier+".txt" ) ); // ouverture du fichier s'il existe
            while ( vSc.hasNextLine() ) { // tant qu'il y a encore une ligne à lire dans le fichier
                String vLigne = vSc.nextLine(); // lecture de la ligne dans le fichier
                this.interpretCommand(vLigne);
            } // while
        } // try
        catch ( final FileNotFoundException pFNFE ) { // si le fichier n'existe pas
            this.aGui.println("Le fichier n'a pas été trouvé.");
        } // catch // lecture
    } // LectureFichierSimple
    /**
     * Affiche le message de fin et désactive toutes entrées utilisateurs.
     */
    private void endGame()
    {
        this.aGui.println( "Thank you for playing.  Good bye." );
        this.aGui.enable( false );
    }
    private boolean Perdu()
    {
        if ((!this.aPlayer.getCondition())&&(this.aPlayer.getNbPas()>4)){
            this.aGui.println("Vous avez perdu !");
            this.aGui.enable( false );
            return true;
        }
        return false;
    }
} // Game
