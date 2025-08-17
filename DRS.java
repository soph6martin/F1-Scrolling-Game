public class DRS extends Entity implements Consumable, Scrollable {
    
    //Location of image file to be drawn for a DRS
    public static final String DRS_IMAGE_FILE = "game_assets/drs.png";
    //Dimensions
    public static final int DRS_WIDTH = 80;
    public static final int DRS_HEIGHT = 60;
    //Speed
    public static final int DRS_DEFAULT_SCROLL_SPEED = 5;
    //Amount of points received when Carlos collides
    public static final int DRS_POINT_VALUE = 40;
    
    private int scrollSpeed = DRS_DEFAULT_SCROLL_SPEED;
    
    public DRS(){
        this(0, 0);        
    }
    
    public DRS(int x, int y){
        super(x, y, DRS_WIDTH, DRS_HEIGHT, DRS_IMAGE_FILE);  
    }
    
    public DRS(int x, int y, String imageFileName){
        super(x, y, DRS_WIDTH, DRS_HEIGHT, imageFileName);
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
    
    //Colliding with a DRS increases the player's score by the specified amount
    public int getPoints(){
        return DRS_POINT_VALUE;
    }
    
    //Colliding with a DRS does not affect the player's crashes left
    public int getDamage(){
        return 0;
    }
    
}
