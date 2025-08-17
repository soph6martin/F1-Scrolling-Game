
public class Martin extends ScrollingGame{

    public static final String INTRO_SPLASH_FILE = "game_assets/splashscreen.gif";
    public static final String BACKGROUND_IMAGE = "game_assets/background.png";
    public static final String WIN_GAME_IMAGE = "game_assets/happycarlos.gif";
    public static final String LOSE_GAME_IMAGE = "game_assets/sadcarlos.gif";
    
    //changed max points to 500
    public static final int WIN_POINT_COUNT = 500;

    //game speeds
    public static final int MARTIN_SPEED_CHANGE_INTERVAL = 30;
    public static final int DEFAULT_GAME_SPEED = 100;
    
    //for spawn entities
    public static final int MAX_GENERATED = 3;
    public static final double CHANCE_CAR = 0.60;
    public static final double CHANCE_TROPHY = 0.80;
    public static final double CHANCE_CARPART = 0.85;

    protected CarlosPlayer player;

    public Martin(){
        super();
    }

    //modifies function to slow down when crashing with a car and speed up when hitting a drs speed boost
    protected void handlePlayerCollision(Consumable collidedWith){
        if (collidedWith instanceof Car)
            this.setGameSpeed(DEFAULT_GAME_SPEED);
        if (collidedWith instanceof DRS){
            if (this.getGameSpeed() + MARTIN_SPEED_CHANGE_INTERVAL <= 300)
                this.setGameSpeed(this.getGameSpeed() + MARTIN_SPEED_CHANGE_INTERVAL);
        }
        score += collidedWith.getPoints();
        player.modifyHP(collidedWith.getDamage());
    }
    

    protected void pregame(){
        this.setBackgroundImage(BACKGROUND_IMAGE);
        player = new CarlosPlayer(STARTING_PLAYER_X, STARTING_PLAYER_Y);
        displayList.add(player); 
        score = 0;
        super.setSplashImage(INTRO_SPLASH_FILE);
    }

    protected void updateGame(){
        //scroll all scrollable Entities on the game board
        scrollEntities();   
        //Spawn new entities only at a certain interval
        if (super.getTicksElapsed() % SPAWN_INTERVAL == 0){
            spawnEntities();
        }
        for (Entity entity : displayList){
            if(player.isCollidingWith(entity) && entity instanceof Consumable){
                Consumable consumable = (Consumable) entity;
                handlePlayerCollision(consumable);
                toBeGC.add(entity); 
            }
        }
        //Update the title text on the top of the window
        setTitleText("Crashes Left: " + player.getHP() + ", Score: "+ score); 
    }

    protected void postgame(){
        if (score >= WIN_POINT_COUNT){
            super.setTitleText("GAME OVER - You Won!");
            super.setSplashImage(WIN_GAME_IMAGE);
        }
        else{
            super.setTitleText("GAME OVER - You Lost!");
            setSplashImage(LOSE_GAME_IMAGE);
        }
        isPaused = true;
    }

    protected boolean isGameOver(){
        if (player.getHP() <= 0 || score >= WIN_POINT_COUNT) 
            return true;   
        else
            return false;
    }

    //spawns car parts as well
    private void spawnEntities(){
        int generatedAtOnce = rand.nextInt(MAX_GENERATED);
        int generated = 0;
        while (generated <= generatedAtOnce){
            double randomized = rand.nextDouble();
            if (randomized <= CHANCE_CAR) { 
                Car car = new Car(getWindowWidth(), rand.nextInt(getWindowHeight() - Car.CAR_HEIGHT));
                if (findCollisions(car).size() == 0)
                    displayList.add(car);
                    generated++;  
            }
            else if (randomized <= CHANCE_TROPHY){
                Trophy trophy = new Trophy(getWindowWidth(), rand.nextInt(getWindowHeight() - Trophy.TROPHY_HEIGHT)); 
                if (findCollisions(trophy).size() == 0)
                    displayList.add(trophy);
                    generated++; 
            }
            else if (randomized <= CHANCE_CARPART){
                CarPart carpart = new CarPart(getWindowWidth(), rand.nextInt(getWindowHeight() - CarPart.CARPART_HEIGHT)); 
                if (findCollisions(carpart).size() == 0)
                    displayList.add(carpart);
                    generated++; 
            }
            else{
                DRS drs = new DRS(getWindowWidth(), rand.nextInt(getWindowHeight() - DRS.DRS_HEIGHT));
                if (findCollisions(drs).size() == 0)
                    displayList.add(drs);
                    generated++;  
            }
        } 
    }

    private void scrollEntities(){
        for (Entity entity : displayList)
            if (entity instanceof Trophy){
                Trophy t = (Trophy) entity;
                t.scroll();   
            }
            else if (entity instanceof DRS){
                DRS drs = (DRS) entity;
                drs.scroll();   
            }
            else if (entity instanceof Car){
                Car c = (Car) entity;
                c.scroll();   
            }
            else if (entity instanceof CarPart){
                CarPart cp = (CarPart) entity;
                cp.scroll();
            }
    }

    //modified to remove speed up and slow down controlled by user
    protected void reactToKey(int key){
        
        //if a splash screen is up, only react to the advance splash key
        if (getSplashImage() != null){
            if (key == ADVANCE_SPLASH_KEY)
                super.setSplashImage(null);
            return;
        }
        else if(key == KEY_PAUSE_GAME){
            if (isPaused == false)
                isPaused = true;
            else
                isPaused = false;
            return;
        }
        else if(key == UP_KEY && player.getY() > 0){
            reactToUpKey();
            return;
        }
        else if(key == DOWN_KEY && player.getY() < getWindowHeight()-player.getHeight()){
            reactToDownKey();
            return;
        }
        else if(key == RIGHT_KEY && player.getX() < getWindowWidth()-player.getWidth()){
            reactToRightKey();
            return;
        }
        else if(key == LEFT_KEY && player.getX() > 0){
            reactToLeftKey();
            return;
        }
    }

    protected void reactToUpKey(){ 
        player.setY(player.getY() - player.getMovementSpeed());
    }
    protected void reactToDownKey(){ 
        player.setY(player.getY() + player.getMovementSpeed());
    }
    protected void reactToRightKey(){ 
        player.setX(player.getX() + player.getMovementSpeed());
    }
    protected void reactToLeftKey(){ 
        player.setX(player.getX() - player.getMovementSpeed());
    }

}
