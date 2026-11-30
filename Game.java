/**
 * Classe Game - le moteur du jeu d'aventure.
 *
 * @author Devouassoux Armand
 */
public class Game
{
    /**L'interface utilisateur */
    private UserInterface aGui;
    
    /**Le moteur de jeu */
    private GameEngine aEngine;
    
    /**
     * instancie un objet de type Game
     */
    public Game()
    {
        this.aEngine = new GameEngine();
        this.aGui = new UserInterface( this.aEngine );
        this.aEngine.setGUI( this.aGui );
    }
} // Game
