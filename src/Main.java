import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("--- MENU ---");
            System.out.println("1. Registrar Empleado Administrativo");
            System.out.println("2. Registrar Empleado Ventas");
            System.out.println("3. Registrar Empleado Horas");
            System.out.println("4. Mostrar todos los empleados");
            System.out.println("5. Buscar empleado por nombre");
            System.out.println("6. Calcular salario de empleado");
            System.out.println("7. Aumentar salario base");
            System.out.println("8. Mostrar mayores de edad");
            System.out.println("9. Salir");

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

                    empleados.add(new EmpleadoAdministrativo(nombreA, edadA, salarioA, bono));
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

                    empleados.add(new EmpleadoVentas(nombreV, edadV, salarioV, ventas, comision));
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

                    empleados.add(new EmpleadoHoras(nombreH, edadH, 0, horas, valor));
                    break;

                case 4:
                    for (Empleado e : empleados) {
                        System.out.println(e);
                    }
                    break;

                case 5:
                    sc.nextLine();
                    System.out.println("Ingrese nombre:");
                    String nombreBuscar = sc.nextLine();

                    for (Empleado e : empleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreBuscar)) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 6:
                    sc.nextLine();
                    System.out.println("Ingrese nombre:");
                    String nombreSalario = sc.nextLine();

                    for (Empleado e : empleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreSalario)) {
                            System.out.println("Salario: " + e.calcularSalario());
                        }
                    }
                    break;

                case 7:
                    sc.nextLine();
                    System.out.println("Ingrese nombre:");
                    String nombreAumento = sc.nextLine();

                    System.out.println("Aumento:");
                    double aumento = sc.nextDouble();

                    for (Empleado e : empleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreAumento)) {
                            e.setSalarioBase(e.getSalarioBase() + aumento);
                        }
                    }
                    break;

                case 8:
                    for (Empleado e : empleados) {
                        if (e.getEdad() >= 18) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 9:
                    System.out.println("prgrama cerrado");
                    break;
            }

        } while (opcion != 9);
    }
}