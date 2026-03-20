import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Empleado> lstempleados = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        EmpleadoAdministrativo ea1 = new EmpleadoAdministrativo("Pedro", 35, 3200000, 120000);
        lstempleados.add(ea1);
        EmpleadoVentas ev1 = new EmpleadoVentas("Paula", 26, 2400000, 36000, 6);
        lstempleados.add(ev1);
        EmpleadoHoras eh1 = new EmpleadoHoras("Jaoquien", 45, 130000, 14, 85000);
        lstempleados.add(eh1);

        int opcion;

        do {
            System.out.println("        ----------MENU----------");
            System.out.println("1. Registrar Empleado Administrativo");
            System.out.println("2. Registrar Empleado Ventas");
            System.out.println("3. Registrar Empleado Horas");
            System.out.println("4. Mostrar todos los empleados");
            System.out.println("5. Mostrar solo los de grado administrativo");
            System.out.println("6. Mostrar solo los de grado ventas");
            System.out.println("7. Mostrar solo los de grado horas");
            System.out.println("8. Buscar empleado por nombre");
            System.out.println("9. Calcular salario de empleado");
            System.out.println("10. Aumentar salario base");
            System.out.println("11. Mostrar mayores de edad");
            System.out.println("12. Salir");
            System.out.println("Inregresa la opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    sc.nextLine();
                    System.out.println("Nombre:");
                    String nombreA = sc.nextLine();
                    System.out.println("Edad:");
                    int edadA = sc.nextInt();
                    System.out.println("Salario base:");
                    double salarioA = sc.nextDouble();
                    System.out.println("Bonificacion:");
                    double bono = sc.nextDouble();

                    lstempleados.add(new EmpleadoAdministrativo(nombreA, edadA, salarioA, bono));

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 2:
                    sc.nextLine();
                    System.out.println("Nombre:");
                    String nombreV = sc.nextLine();
                    System.out.println("Edad:");
                    int edadV = sc.nextInt();
                    System.out.println("Salario base:");
                    double salarioV = sc.nextDouble();
                    System.out.println("Total ventas:");
                    double ventas = sc.nextDouble();
                    System.out.println("Comision:");
                    double comision = sc.nextDouble();

                    lstempleados.add(new EmpleadoVentas(nombreV, edadV, salarioV, ventas, comision));

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.println("Nombre:");
                    String nombreH = sc.nextLine();
                    System.out.println("Edad:");
                    int edadH = sc.nextInt();
                    System.out.println("Horas trabajadas:");
                    int horas = sc.nextInt();
                    System.out.println("Valor hora:");
                    double valor = sc.nextDouble();

                    lstempleados.add(new EmpleadoHoras(nombreH, edadH, 0, horas, valor));

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;


                case 4:
                    sc.nextLine();
                    for (Empleado e : lstempleados) {

                        System.out.println(e);
                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();

                    break;


                case 5:
                    sc.nextLine();
                    for(Empleado e : lstempleados){
                        if (e instanceof EmpleadoAdministrativo) {

                            System.out.println(e);
                        }

                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 6:
                    sc.nextLine();
                    for(Empleado e : lstempleados){
                        if (e instanceof EmpleadoVentas) {

                            System.out.println(e);
                        }

                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;


                case 7:
                    sc.nextLine();
                    for(Empleado e: lstempleados){

                        if (e instanceof EmpleadoHoras) {

                            System.out.println(e);
                        }
                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;
                case 8:
                    sc.nextLine();
                    System.out.println("Ingrese nombre:");
                    String nombreBuscar = sc.nextLine();

                    for (Empleado e : lstempleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreBuscar)) {
                            System.out.println(e);
                        }
                    }


                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 9:
                    sc.nextLine();
                    System.out.println("Ingrese nombre:");
                    String nombreSalario = sc.nextLine();

                    for (Empleado e : lstempleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreSalario)) {
                            System.out.println("Salario: " + e.calcularSalario());
                        }
                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 10:
                    sc.nextLine();
                    System.out.println("Ingrese nombre:");
                    String nombreAumento = sc.nextLine();

                    System.out.println("Aumento:");
                    double aumento = sc.nextDouble();

                    for (Empleado e : lstempleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreAumento)) {
                            e.setSalarioBase(e.getSalarioBase() + aumento);
                        }
                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 11:
                    for (Empleado e : lstempleados) {
                        if (e.getEdad() >= 18) {
                            System.out.println(e);
                        }
                    }

                    sc.nextLine();
                    System.out.println("--Presiona enter para volver al menu--");
                    sc.nextLine();
                    break;

                case 12:
                    System.out.println("prgrama cerrado");
                    break;
            }

        } while (opcion != 12);
    }
}