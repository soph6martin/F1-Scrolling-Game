public class CarlosPlayer extends Entity {
   
    //Location of image file to be drawn for a Player
    public static final String CARLOS_IMAGE_FILE = "game_assets/carlos.png";
    //Dimensions
    public static final int CARLOS_WIDTH = 90;  
    public static final int CARLOS_HEIGHT = 95;
    //Default speed
    public static final int DEFAULT_MOVEMENT_SPEED = 7;
    //Starting crashes
    public static final int STARTING_CRASHES = 3;
    
    //Current movement speed
    private int movementSpeed;
    //Remaining crashes left -- indicates the number of crashes
    // that the player can take before the game is over
    private int cl;
    
    
    public CarlosPlayer(){
       this(0, 0);        
    }
    
    public CarlosPlayer(int x, int y){
       super(x, y, CARLOS_WIDTH, CARLOS_HEIGHT, CARLOS_IMAGE_FILE);  
       this.cl = STARTING_CRASHES;
       this.movementSpeed = DEFAULT_MOVEMENT_SPEED;
    }
    
    
    //Retrieve and set the Player's current movement speed 
    //movement speed is the numebr of pixels the Player Entity
    //moves when an arrow key is pressed
    public int getMovementSpeed(){
       return this.movementSpeed;
        
    }
    
    public void setMovementSpeed(int newSpeed){
       this.movementSpeed = newSpeed;
    }  
    
    
    //Retrieve the Player's current HP
    public int getHP(){
       return cl;
    }
    
    
    //Set the player's crashes left to a specific value.
    //Returns an boolean indicating if Player still has crashes remaining
    public boolean setHP(int newHP){
       this.cl = newHP;
       return (this.cl > 0);
    }
    
    //Set the player's crashes left to a specific value.
    //Returns an boolean indicating if Player still has crashes remaining
    public boolean modifyHP(int delta){
       this.cl += delta;
       return (this.cl > 0);
    }    
    
    
    
    
 }
 
