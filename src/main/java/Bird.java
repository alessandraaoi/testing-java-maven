
import java.util.ArrayList;
import java.util.Scanner;

public class Bird {

    //Atributos

    private String species;
    private String colour;
    private double price;
    public static ArrayList<Bird> catalog = new ArrayList<>();

    // Constructor

    public Bird(String species, String colour, double price) {
        this.species = species;
        this.colour = colour;
        this.price = price;
    }

    // Getters

    public String getSpecies() {
        return species;
    }
    public String getColour() {
        return colour;
    }
    public double getPrice() {
        return price;
    }

    //Setters

    public void setSpecies(String species) {
        this.species = species;
    }
    public void setColour(String colour) {
        this.colour = colour;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    //Catalogo default
    public static ArrayList<Bird> startCatalog() {
        ArrayList<Bird> catalog = new ArrayList<>();
        catalog.add(new Bird("Canario", "Amarillo", 25.0));
        catalog.add(new Bird("Periquito", "Azul", 15.0));
        catalog.add(new Bird("Loro", "Verde", 120.0));
        catalog.add(new Bird("Jilguero", "Marrón", 35.0));
        return catalog;
    }

    //Metodo: alta pajaros
    public static Bird registerBird(Scanner sc) {
        System.out.println("Introduce la especie: ");
        String species = sc.nextLine();

        System.out.println("Introduce el color: ");
        String colour = sc.nextLine();

        System.out.println("Introduce el precio (utiliza una coma!): ");
        String priceInput = sc.nextLine();

        // Evita errores por si el usuario introduce el valor con "." en vez de "," ;
        double price = Double.parseDouble(priceInput.replace(",", "."));

        return new Bird(species, colour, price);
    }

    //Metodo: buscar por especie
    //Retorno: ArrayList pájaros encontrados en total (catalogo default + altas de nuevos pájaros por parte del usuario)
    public static ArrayList<Bird> searchForSpecies (Scanner sc, ArrayList<Bird> catalog) {
        System.out.println("Introduce la especie que buscas: ");
        String speciesSearch = sc.nextLine();

        //ArrayList para guardar los pájaros encontrados que coincidan con la especie introducida por el usuario
        ArrayList<Bird> foundBirds = new ArrayList<>();

        for (Bird b : catalog) {
            if (b.getSpecies().equalsIgnoreCase(speciesSearch)) {
                foundBirds.add(b);
            }
        }

        //Devuelvo un ArrayList de todos los pájaros pertenecientes a la especie introducida por el usuario
        return foundBirds;
    }

}
