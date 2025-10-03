package pokemon;

class WaterPokemon extends Pokemon {
    private int internalLiters;
    private int wetness;

    public WaterPokemon(String name, String type, int hitpoints, int internalLiters, int wetness) {
        super(name,type,hitpoints);
        this.internalLiters = internalLiters;
        this.wetness = wetness;
    }
    public void waterPump(){
        System.out.println(this.getName() + " used waterpump!");
    }
    public void tsunami(){
        System.out.println(this.getName() + " used tsunami!");
    }
    @Override
    public void eats(){
        System.out.println("This " + this.getName() + " likes to eat fish");
    }
    //Getters & Setters
    public int getInternalLiters() {
        return internalLiters;
    }
    public void setInternalLiters(int internalLiters) {
        this.internalLiters = internalLiters;
    }
    public int getWetness() {
        return wetness;
    }
    public void setWetness(int wetness) {
        this.wetness = wetness;
    }
}
