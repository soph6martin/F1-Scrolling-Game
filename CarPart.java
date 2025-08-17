public class CarPart extends Entity implements Consumable, Scrollable{
    //Location of image file to be drawn for a car part
    public static final String CARPART_IMAGE_FILE = "game_assets/carpart.png";
    //Dimensions of the car part  
    public static final int CARPART_WIDTH = 70;
    public static final int CARPART_HEIGHT = 70;
    //Speed
    public static final int CARPART_DEFAULT_SCROLL_SPEED = 5;
    
    private int scrollSpeed = CARPART_DEFAULT_SCROLL_SPEED;
    
    public CarPart(){
        this(0, 0);        
    }
    
    public CarPart(int x, int y){
        super(x, y, CARPART_WIDTH, CARPART_HEIGHT, CARPART_IMAGE_FILE);  
    }
    
    public CarPart(int x, int y, String imageFileName){
        super(x, y, CARPART_WIDTH, CARPART_HEIGHT, imageFileName);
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
    
    //Colliding with a car part does not increase the users score
    public int getPoints(){
        return 0;
    }
    
    //Colliding with a car part increases the amount of crashes left
    public int getDamage(){
        return 1;
    }
    
}
