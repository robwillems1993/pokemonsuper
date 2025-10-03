package pokemon;

class FirePokemon extends Pokemon {
    private int internalHeat;
    private int externalHeat;

    public FirePokemon(String name, String type, int hitpoints, int internalHeat, int externalHeat) {
        super(name,type,hitpoints);
        this.internalHeat = internalHeat;
        this.externalHeat = externalHeat;
    }
    public void flameThrower(){
        System.out.println(this.getName() + " used Flamethrower!");
    }
    public void fireBall(){
        System.out.println(this.getName() + " used Fireball!");
    }
    @Override
    public void speaks(String sounds) {
        System.out.println(this.getName()+ ": " + sounds);
    }
    @Override
    public void eats(){
        System.out.println("This " + this.getName() + " likes to eat berries");
    }
    //Getters & Setters
    public int getInternalHeat() {
        return internalHeat;
    }
    public void setInternalHeat(int internalHeat) {
        this.internalHeat = internalHeat;
    }
    public int getExternalHeat() {
        return externalHeat;
    }
    public void setExternalHeat(int externalHeat) {
        this.externalHeat = externalHeat;
    }
}
