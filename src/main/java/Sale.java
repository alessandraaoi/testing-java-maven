import java.util.ArrayList;
import java.util.Scanner;

public class Sale {

    //Atributos

    private Client client;
    private ArrayList<Bird> salesLines; //Cada venta contiene varios pajaros
    private String date;

    //Constructor

    public Sale(Client client, ArrayList<Bird> salesLines, String date) {
        this.client = client;
        this.salesLines = salesLines;
        this.date = date;
    }

    //Getters

    public Client getClient() {
        return client;
    }

    public ArrayList<Bird> getSalesLines() {
        return salesLines;
    }

    public String getDate() {
        return date;
    }

    //Metodo: calcular total de la compra
    public double calculateTotal() {
        double total = 0;
        for (Bird b : salesLines) {
            total += b.getPrice();
        }
        return total;
    }

    //Metodo: nueva venta
    //Parametros: datos introducidos por el usuario (sc), clientes, pájaros
    public static Sale registerSale (Scanner sc, ArrayList<Client> clients, ArrayList<Bird> catalog) {
        System.out.println("Nueva venta");
        System.out.println("Introduce el DNI del cliente: ");
        String dniSale = sc.nextLine();

        //Buscar cliente

        //Utilizo el metodo declarado en Client.java para comprobar si el DNI introducido corresponde a un cliente o no;
        Client purchasingClient = Client.searchForDni(dniSale, clients);

        if (purchasingClient == null) {
            System.out.println("Ningún cliente encontrado con este DNI.");
            return null;
        } else {
            System.out.println("Cliente encontrado: " + purchasingClient.getName());
        }

        //Elegir pájaros

        //Creo un nuevo ArrayList para guardar los pajaros comprados
        ArrayList<Bird> purchasedBirds = new ArrayList<>();

        int optionBird;

        String continueSale;

        do {

            //Bucle FOR para recorrer todos los elementos del catalogo
            for (int i = 0; i < catalog.size(); i++) {
                Bird b = catalog.get(i);
                // i+1 para enumerar los pájaros
                System.out.println((i+1) + ". " + b.getSpecies() + ", " + b.getColour() + ", " + b.getPrice());
            }

            System.out.println("Selecciona los números de los pájaros que deseas comprar");

            //Elección del usuario del (los) pájaro(s) que quiere comprar
            optionBird = sc.nextInt();
            sc.nextLine();

            if (optionBird > 0 && optionBird <= catalog.size()) {
                Bird chosenBird = catalog.get(optionBird - 1);

                //Guardo los pájaros elegidos por el usuario en el ArrayList de pájaros comprados declarado arriba ( .53)
                purchasedBirds.add(chosenBird);
                System.out.println("Pajaro añadido a la lista de la compra");
            } else {
                System.out.println("Opción no válida");
            }

            System.out.println("Quieres añadir otro pajaro a tu lista de la compra? SI/NO");
            continueSale = sc.nextLine();

        } while (continueSale.equalsIgnoreCase("si"));

        if (purchasedBirds.isEmpty()) {
            System.out.println("No se ha seleccionado ningún pájaro");
            return null;
        }

        //Else
        System.out.println("Introduce la fecha de la venta: ");
        String date = sc.nextLine();

        //Retorno: nuevo objeto Sale (nueva venta)
        Sale newSale = new Sale(purchasingClient, purchasedBirds, date);

        return newSale;
    }

    //Metodo: mostrar ventas
    public void showAllSales () {
        System.out.println(client.getName() + ", has efectuado la siguiente compra:");
        System.out.println("En fecha: " + date);
        System.out.println("Has comprado los siguientes pájaros: ");

        for (Bird b : salesLines) {
            System.out.println("- " + b.getSpecies() + ", " + b.getColour() + ", " + b.getPrice() + "$");
        }

        System.out.println("Total: " + calculateTotal() + "$");
    }

    //Metodo: mostrar ventas por cliente
    public static void showSalesForClient (Scanner sc, ArrayList<Sale> sales, ArrayList<Client> clients) {
        System.out.println("Introduce el DNI del cliente: ");
        String dni = sc.nextLine();

        //Valido si el dni existe
        Client existingClient = Client.searchForDni(dni, clients);
        if (existingClient == null) {
            System.out.println("No hay ningún cliente con este DNI.");
            return;
        }

        //Creo una var boolean para guardar el valor true o false de una venta asociada al dni introducido por el usuario
        boolean found = false;

        for (Sale s : sales) {
            if (s.getClient().getDni().equalsIgnoreCase(dni)) {

                //Si el dni corresponde, found = true
                found = true;
                System.out.println(s.getClient().getName());
                System.out.println("Fecha de la venta: " + s.getDate());
                System.out.println("Pájaros comprados: ");

                //Recorro el ArrayList de los pájaros comprados
                for (Bird b : s.getSalesLines()) {
                    System.out.println("- " + b.getSpecies() + ", " + b.getColour() + ", " + b.getPrice() + "$");
                    System.out.println(("Total: " + s.calculateTotal() + "$"));
                }
            }

        }
        if (!found) {
            System.out.println("Este cliente no ha efecatuado ninguna compra aún :(");
        }
    }
}
