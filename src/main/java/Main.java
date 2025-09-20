
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido/a!");
        System.out.println("Registra tus datos como nuevo cliente para poder realizar una nueva compra!");

        //ArrayList para guardar clientes
        ArrayList<Client> clients = Client.defaultClients();

        //ArrayList para guardar ventas
        ArrayList<Sale> sales = new ArrayList<>();

        //ArrayList para guardar pájaros
        ArrayList<Bird> catalog = Bird.startCatalog();


        int option;

        do {
            //Menú principal
            System.out.println("\n MENÚ PRINCIPAL");
            System.out.println("1. Gestión de clientes");
            System.out.println("2. Gestión de pájaros");
            System.out.println("3. Realizar venta");
            System.out.println("4. Mostrar ventas");
            System.out.println("0. Salir");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                //Gestión de clientes
                case 1 -> {
                    int submenu;

                    //Submenu: gestión de clientes
                    do {
                        System.out.println("\n GESTIÓN DE CLIENTES");
                        System.out.println("1. Alta de cliente");
                        System.out.println("2. Baja de cliente");
                        System.out.println("3. Modificación de cliente");
                        System.out.println("4. Búsqueda por DNI");
                        System.out.println("5. Listado de todos los clientes");
                        System.out.println("0. Volver");
                        submenu = sc.nextInt();
                        sc.nextLine();

                        switch (submenu) {

                            //Alta de cliente
                            case 1 -> {
                                Client newClient = Client.registerClient(sc);
                                clients.add(newClient);
                                System.out.println("Cliente añadido correctamente");
                            }

                            //Baja de cliente
                            case 2 -> {
                                Client deleted = Client.quitClient(sc, clients);
                                if(deleted != null) {
                                    System.out.println("Cliente " + deleted.getName() + " eliminado correctamente");
                                } else {
                                    System.out.println("Ningún cliente encontrado con este DNI");
                                }
                            }

                            //Modificar un cliente
                            case 3 -> {
                                Client edited = Client.editClient(sc, clients);
                                if (edited != null) {
                                    System.out.println("Cliente modificado correctamente:");
                                    System.out.println("Nuevos datos. Nombre: " + edited.getName() + ", Telefono: " + edited.getPhone() + ", email: " + edited.getEmail());
                                } else {
                                    System.out.println("Ningún cliente encontrado con este DNI");
                                }
                            }

                            //Busqueda por DNI
                            case 4 -> {
                                System.out.println("Introduce el DNI que buscas: ");
                                String dniSearch = sc.nextLine();
                                Client searched = Client.searchForDni(dniSearch, clients);
                                if (searched != null) {
                                    System.out.println("Cliente encontrado");
                                    System.out.println("Nombre: " + searched.getName() + ", Telefono: " + searched.getPhone() + ", email: " + searched.getEmail());
                                } else {
                                    System.out.println("Ningún cliente encontrado con este DNI");
                                }
                            }

                            //Listado de clientes
                            case 5 -> {
                                if (clients.isEmpty()) {
                                    System.out.println("No hay clientes registrados");
                                } else {
                                    System.out.println("LISTADO DE CLIENTES: ");
                                    for (Client c : clients) {
                                        System.out.println("Nombre: " + c.getName() + ", DNI: " + c.getDni());
                                    }
                                }
                            }

                            case 0 -> {
                                System.out.println("Has vuelto al menu principal");
                            }

                            default -> System.out.println("Opción no válida");

                        }

                    } while (submenu != 0);
                }

                //Gestión de pajaros
                case 2 -> {

                    int submenu2;

                    //Submenu: gestion de pajaros
                    do {
                        System.out.println("\n GESTIÓN DE PÁJAROS");
                        System.out.println("1. Alta de pájaros disponibles en el catálogo");
                        System.out.println("2. Listado de todo el catálogo de pajaros");
                        System.out.println("3. Búsuqeda por especie");
                        System.out.println("0. Volver");
                        submenu2 = sc.nextInt();
                        sc.nextLine();

                        switch (submenu2) {

                            //Alta de pájaro
                            case 1 -> {
                                Bird newBird = Bird.registerBird(sc);
                                catalog.add(newBird);
                                System.out.println("Pájaro añadido correctamente al catalogo");
                                System.out.println(newBird.getSpecies() + ", " + newBird.getColour() + ", " + newBird.getPrice());
                            }

                            //Listado de pajaros
                            case 2 -> {
                                if (catalog.isEmpty()) {
                                    System.out.println("No hay pájaros disponibles en el catalogo");
                                } else {
                                    System.out.println("LISTADO DE PÁJAROS DISPONIBLES: ");
                                    for (Bird b : catalog) {
                                        System.out.println("Especie: " + b.getSpecies() + ", Color: " + b.getColour() + ", Precio: " + b.getPrice());
                                    }
                                }
                            }

                            //Busqueda por especie
                            case 3 -> {
                                ArrayList<Bird> foundBirds = Bird.searchForSpecies(sc, catalog);
                                if (!foundBirds.isEmpty()) {
                                    System.out.println("Pajaro/s encontrado/s: ");
                                    for (Bird b : foundBirds) {
                                        System.out.println("Color: " + b.getColour() + ", precio: " + b.getPrice());
                                    }
                                } else {
                                    System.out.println("No disponemos de ningún pájaro perteneciente a esta especie en nuestro catalogo :(");
                                }
                            }

                            case 0 -> {
                                System.out.println("Has vuelto al menu principal");
                            }

                            default -> System.out.println("Opción no válida");
                        }
                    } while (submenu2 != 0);
                }

                //Realizar una venta
                case 3 -> {
                    Sale newSale = Sale.registerSale(sc,clients,catalog);
                    if (newSale != null) {
                        sales.add(newSale);
                        System.out.println("Venta realizada correctamente!");
                        System.out.println("Pulse 4 para ver el resumem de su compra");
                    }

                }

                //Submenu: mostrar ventas
                case 4 -> {

                    int submenu4;

                    do {
                        System.out.println("\n MOSTRAR VENTAS");
                        System.out.println("1. Mostrar todas las ventas realizadas");
                        System.out.println("2. Mostrar ventas por clientes");
                        System.out.println("0. Volver");
                        submenu4 = sc.nextInt();
                        sc.nextLine();

                        switch (submenu4) {

                            //Mostrar todas las ventas
                            case 1 -> {
                                if (sales.isEmpty()) {
                                    System.out.println("No se ha registrado ninguna venta");
                                } else {
                                    System.out.println("Venta(s) registrada(s): ");
                                    for (Sale s : sales) {
                                        s.showAllSales();
                                    }
                                }
                            }

                            //Mostrar venta por cliente
                            case 2 -> {
                                Sale.showSalesForClient(sc, sales, clients);
                            }

                            case 0 -> {
                                System.out.println("Has vuelto al menu principal");
                            }

                            default -> System.out.println("Opción no válida");
                        }
                    } while (submenu4 != 0);

                }

                case 0 -> {
                    System.out.print("¿Estás seguro de que deseas salir? (SI/NO): ");
                    String choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("si")) {
                        System.out.println("Has salido del menu principal. Gracias! Adeu");
                        return;
                    } else {
                        option = -1; // Option = -1 para que option != 0 e interrumpa el bucle; el default de switch detectará la opción no válida;
                    }
                }

                default -> System.out.println("Opción no válida");
            }

        } while (option != 0);
        sc.close();
    }
}
