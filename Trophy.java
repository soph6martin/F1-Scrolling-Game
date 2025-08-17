public class Trophy extends Entity implements Consumable, Scrollable {
    
    //Location of image file to be drawn for a trophy
    public static final String TROPHY_IMAGE_FILE = "game_assets/trophy.png";
    //Dimensions of the trophy  
    public static final int TROPHY_WIDTH = 70;
    public static final int TROPHY_HEIGHT = 70;
    //Speed
    public static final int TROPHY_DEFAULT_SCROLL_SPEED = 5;
    //Amount of points received when player collides with a trophy
    public static final int TROPHY_POINT_VALUE = 20;
    
    private int scrollSpeed = TROPHY_DEFAULT_SCROLL_SPEED;
    
    public Trophy(){
        this(0, 0);        
    }
    
    public Trophy(int x, int y){
        super(x, y, TROPHY_WIDTH, TROPHY_HEIGHT, TROPHY_IMAGE_FILE);  
    }
    
    public Trophy(int x, int y, String imageFileName){
        super(x, y, TROPHY_WIDTH, TROPHY_HEIGHT, imageFileName);
    }
    
    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    

    public void scroll(){
        setX(getX() - this.scrollSpeed);
    }
    
    //Colliding with a trophy increases the player's score by the specified amount
    public int getPoints(){
        return TROPHY_POINT_VALUE;
    }
    
    //Colliding with a trophy does not affect the player's crashes left
    public int getDamage(){
        return 0;
    }
    
}
    
