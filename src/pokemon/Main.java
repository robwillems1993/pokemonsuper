package pokemon;

public class Main {
    public static void main(String[]args){
        WaterPokemon squirtle = new WaterPokemon("Squirtle", "Water", 100, 5, 100);
        ElectricPokemon pikachu = new ElectricPokemon("Pikachu", "Pikachu", 100, 1000, 500);
        FirePokemon charmander = new FirePokemon("Charmander", "Charmander", 100, 100, 40);
        GrassPokemon bulbasaur = new GrassPokemon("Bulbasaur", "Bulbasaur", 100, 100, 50);

        squirtle.eats();
        squirtle.waterPump();

        pikachu.eats();
        pikachu.speaks("Pika pika");

        charmander.eats();
        charmander.speaks("Char char");
        charmander.fireBall();

        bulbasaur.eats();
        bulbasaur.sunBeam();
        bulbasaur.speaks("Bulba!");
    }
}


