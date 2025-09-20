import java.util.ArrayList;
import java.util.Scanner;


public class Client {

    //Atributos

    private String name;
    private String dni;
    private String phone;
    private String email;

    //Constructor

    public Client(String name, String dni, String phone, String email) {
        this.name = name;
        this.dni = dni;
        this.phone = phone;
        this.email = email;
    }

    //Getters

    public String getName() {
        return name;
    }

    public String getDni() {
        return dni;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    //Setters
    //No creo ningún setter para el DNI, siendo un identificador y por tanto un dato que no puede cambiarse

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    //Metodo: alta clientes
    public static Client registerClient(Scanner sc) {
        System.out.println("Introduce el nombre: ");
        String name = sc.nextLine();

        System.out.println("Introduce el DNI: ");
        String dni = sc.nextLine();

        System.out.println("Introduce el teléfono: ");
        String phone = sc.nextLine();

        System.out.println("Introduce el email: ");
        String email = sc.nextLine();

        return new Client(name, dni, phone, email);
    }

    //Lista de clientes default
    public static ArrayList<Client> defaultClients() {
        ArrayList<Client> defaultClients = new ArrayList<>();
        defaultClients.add(new Client("Alessandra", "111222333Y", "123", "alessandra@gmail.com"));
        defaultClients.add(new Client("Oscar", "444555666Z", "456", "oscar@gmail.com"));
        defaultClients.add(new Client("Katherine", "W555666777E", "567", "katherine@gmail.com"));
        defaultClients.add(new Client("Pablo", "777888999L", "789", "pablo@gmail.com"));
        return defaultClients;
    }

    //Metodo: baja cliente
    //Retorno: objeto Client para poder enseñar datos en consola
    public static Client quitClient(Scanner sc, ArrayList<Client> clients) {
        System.out.println("Introduce el DNI del cliente para darlo de baja: ");
        String dniQuit = sc.nextLine();

        //For
        for (int i = 0; i < clients.size(); i++) {
            Client c = clients.get(i);
            //Uso IgnoreCase para evitar errores si el cliente introduce datos con minusculas o mayusculas
            if (c.getDni().equalsIgnoreCase(dniQuit)) {
                clients.remove(i);
                return c;
            }
        }
        return null; //Si no se encuentra nigngún cliente con el dni introducido por el usuario
    }

    //Metodo: modificar cliente
    public static Client editClient (Scanner sc, ArrayList<Client> clients) {
        System.out.println("Introduce el DNI del cliente para modificar sus datos: ");
        String dniEdit = sc.nextLine();

        //For each: recorro todos los clientes hasta encontrar el dni introducido por el usuario
        for (Client c : clients) {
            if (c.getDni().equalsIgnoreCase(dniEdit)) {
                System.out.println("Cliente encontrado. Modifica los datos de: " + c.getName());

                System.out.println("Nuevo nombre (pulse enter para no cambiar): ");
                String newName = sc.nextLine();
                if (!newName.isEmpty()) {
                    c.setName(newName);
                }

                System.out.println("Nuevo telefono (pulse enter para no cambiar): ");
                String newPhone = sc.nextLine();
                if(!newPhone.isEmpty()) {
                    c.setPhone(newPhone);
                }

                System.out.println("Nuevo email (pulse enter para no cambiar): ");
                String newEmail = sc.nextLine();
                if(!newEmail.isEmpty()) {
                    c.setEmail(newEmail);
                }

                return c;
            }
        }
        return null; //Si no se encuentra nigngún cliente con el dni introducido por el usuario
    }

    //Metodo: buscar por DNI
    public static Client searchForDni (String dni, ArrayList<Client> clients) {

        for (Client c : clients) {
            if (c.getDni().equalsIgnoreCase(dni)) {
                return c;
            }
        }
        return null; //Si no se encuentra nigngún cliente con el dni introducido por el usuario
    }
}


