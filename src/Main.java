import java.util.ArrayList;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int opc=0;
        Scanner sc = new Scanner(System.in);
        Cuentabancaria uno = new Cuentabancaria();
        List <Cuentabancaria> cuentas = new ArrayList();
        do{
            System.out.println("Menu ");
            System.out.println("1. Crear Cuenta");
            System.out.println("2. Elegir Cuenta");
            System.out.println("3. Ver cuentas");
            opc = sc.nextInt();
            switch (opc){
                case 1:
                    System.out.println("Digite numero de cuenta: ");
                    uno.setNumeroCuenta(sc.next());
                    System.out.println("Digite el tipo de cuenta: ");
                    uno.setTipoCuenta(sc.nextInt());
                    System.out.println("Digite el DNI del cliente: ");
                    uno.setDni(sc.nextInt());
                    System.out.println("Digite el saldo actual: ");
                    uno.setSaldo(sc.nextInt());
                    cuentas.add(new Cuentabancaria(uno.getNumeroCuenta(), uno.getTipoCuenta(), uno.getDni(), uno.getSaldo()));
                    break;
                case 2:
                    String cuen;
                    int opc2=0;
                    System.out.println("Digite el numero de cuenta a escoger ");
                    cuen = sc.next();
                    for(Cuentabancaria c : cuentas){
                        if(cuen.equals(c.getNumeroCuenta())){
                            do {
                                System.out.println("1. Retiro");
                                System.out.println("2. Extraccion rapida (20%)");
                                System.out.println("3. Consultar saldo");
                                System.out.println("4. Consultar datos de cuenta");
                                System.out.println("5. Ingresar dinero");
                                System.out.println("6. Salir");
                                opc2 = sc.nextInt();
                                switch (opc2) {
                                    case 1:
                                        System.out.println("Ingrese el monto a retirar: ");
                                        int monto = sc.nextInt();
                                        System.out.println(uno.Retiro(monto));
                                        System.out.println("Su saldo es: " + uno.getSaldo());
                                        break;
                                    case 2:
                                        System.out.println("Retiro rapido 20%");
                                        uno.Extraccion();
                                        break;
                                    case 3:
                                        System.out.println(uno.getSaldo());
                                        break;
                                    case 4:
                                        System.out.println(uno.toString());
                                        break;
                                    case 5:
                                        System.out.println("Digite la cantidad que va ingresar a su cuenta: ");
                                        int ingreso = sc.nextInt();
                                        System.out.println(uno.Ingresar(ingreso));
                                        System.out.println("Su saldo es: " + uno.getSaldo());
                                        break;
                                    default:
                                        if(opc2==6){
                                            System.out.println("SALIR");
                                        }else{
                                            System.out.println("OPCION INVALIDA");
                                        }
                                        break;
                                }
                            }while(opc2<=5);
                        }else{
                            System.out.println("Cuenta no encontrada");
                        }
                    }
                    break;
                case 3:
                    for(Cuentabancaria cuenta: cuentas){
                        System.out.println(cuenta);
                    }

                case 4:
                    System.out.println("Salir");
                    break;
                default:
                    System.out.println("opcion invalida");

            }
        }while(opc <= 4);

    }
}