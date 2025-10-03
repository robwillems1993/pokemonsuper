package pokemon;

class ElectricPokemon extends Pokemon {
    private int watts;
    private int volts;

    public ElectricPokemon(String name, String type, int hitpoints, int watts, int volts) {
        super(name,type,hitpoints);
        this.watts = watts;
        this.volts = volts;
    }
    public void quickBolt(){
        System.out.println(this.getName() + " used quickbolt!");
    }
    public void electroBall(){
        System.out.println(this.getName() + " used electroball!");
    }
    @Override
    public void speaks(String sounds) {
        System.out.println(this.getName()+ ": " + sounds);
    }
    @Override
    public void eats(){
        System.out.println("This " + this.getName() + " likes to eat pies");
    }
    //Getters & Setters
    public int getWatts() {
        return watts;
    }
    public void setWatts(int watts) {
        this.watts = watts;
    }
    public int getVolts() {
        return volts;
    }
    public void setVolts(int volts) {
        this.volts = volts;
    }
}
