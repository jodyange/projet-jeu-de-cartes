package vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;

/**
 * This class defines various interface settings such as window dimensions, fonts, and colors
 * that are used across the game's graphical user interface.
 */
public class InterfaceSetting {
    private static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
       
    /**
     * The width of the game window.
     */
    public static int WIDTH = screenSize.width;

    /**
     * The height of the game window.
     */
    public static int HEIGHT = screenSize.height;

    /**
     * The font used for buttons throughout the interface.
     */
    public static Font BTN_FONT = new Font("Arial", Font.BOLD, 25);

    /**
     * The font used for general text in the interface.
     */
    public static Font TEXT_FONT = new Font("Serif", Font.BOLD, 14);

    /**
     * The color used to indicate a successful action (green).
     */
    public static Color OK_COLOR = new Color(76, 175, 80);

    /**
     * The color used to indicate a warning (yellow-orange).
     */
    public static Color WARNING_COLOR = new Color(254, 161, 18);

    /**
     * The color used to indicate danger or critical situations (red).
     */
    public static Color DANGER_COLOR = new Color(245, 18, 18);  

    public static Dimension DIMENSION_POCHE_VISIBLE = new Dimension(450, 260);
  
    public static Dimension DIMENSION_MAIN = new Dimension(700, 260);
    
    public static Dimension DIMENSION_PIOCHE= new Dimension(120, 160);

    public static Dimension DIMENSION_CROUPIER = new Dimension(750, 500);

    public static Dimension DIMENSION_JOUEUR = new Dimension(250, 300);
    
    public static int DECALAGE_CARTE = 60;


}