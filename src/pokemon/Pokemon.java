package pokemon;

abstract class Pokemon {
    private String name;
    private String type;
    private int hitpoints;

    public Pokemon(String name, String type, int hitpoints) {
        this.name=name;
        this.type=type;
        this.hitpoints=hitpoints;
    }
    public void speaks(String sounds){
        System.out.println("This Pokemon can't speak");
    }
    public void eats(){}

    //Getters & Setters
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getType(){
        return type;
    }
    public void setType(String type){
        this.type=type;
    }
    public int getHitpoints(){
        return hitpoints;
    }
    public void setHitpoints(int hitpoints){
        this.hitpoints=hitpoints;
    }
}