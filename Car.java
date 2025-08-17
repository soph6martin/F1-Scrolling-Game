public class Car extends Entity implements Consumable, Scrollable {
    
    //Location of image file to be drawn for an car
    public static final String CAR_IMAGE_FILE = "game_assets/car.png";
    //Dimensions of the car    
    public static final int CAR_WIDTH = 130; 
    public static final int CAR_HEIGHT = 55;
    //Speed that the car moves each time the game scrolls
    public static final int CAR_DEFAULT_SCROLL_SPEED = 5;

    private int scrollSpeed = CAR_DEFAULT_SCROLL_SPEED;
        
    public Car(){
        this(0, 0);        
    }
    
    public Car(int x, int y){
        super(x, y, CAR_WIDTH, CAR_HEIGHT, CAR_IMAGE_FILE);  
    }
    
    
    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    
    //Move the avoid left by the scroll speed
    public void scroll(){
        setX(getX() - this.scrollSpeed);
    }
    
    //Colliding with an Car docks the player points
    public int getPoints(){
       return -20;
    }
    
    //Colliding with an Car Reduces players crashes left by 1
    public int getDamage(){
        return -1;
    }
    
}

