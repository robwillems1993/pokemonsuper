package pokemon;

class GrassPokemon extends Pokemon {
    private int internalEnergy;
    private int storedSunlight;

    public GrassPokemon(String name, String type, int hitpoints, int internalEnergy, int storedSunlight) {
        super(name,type,hitpoints);
        this.internalEnergy = internalEnergy;
        this.storedSunlight = storedSunlight;
    }
    public void leafSeed(){
        System.out.println(this.getName() + " used leafseed!");
    }
    public void sunBeam(){
        System.out.println(this.getName() + " used sunbeam!");
    }
    @Override
    public void speaks(String sounds) {
        System.out.println(this.getName()+ ": " + sounds);
    }
    @Override
    public void eats(){
        System.out.println("This " + this.getName() + " likes to eat leaves");
    }
    //Getters & Setters
    public int getInternalEnergy() {
        return internalEnergy;
    }
    public void setInternalEnergy(int internalEnergy) {
        this.internalEnergy = internalEnergy;
    }
    public int getStoredSunlight() {
        return storedSunlight;
    }
    public void setStoredSunlight(int storedSunlight) {
        this.storedSunlight = storedSunlight;
    }
}
