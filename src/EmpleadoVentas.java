public class EmpleadoVentas extends Empleado{

    private double totalVentas;
    private double comision;

    public EmpleadoVentas() {
    }

    public EmpleadoVentas(String nombre, int edad, double salarioBase, double totalVentas, double comision) {
        super(nombre, edad, salarioBase);
        this.totalVentas = totalVentas;
        this.comision = comision;
    }

    public double getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(double totalVentas) {
        this.totalVentas = totalVentas;
    }

    public double getComision() {
        return comision;
    }

    public void setComision(double comision) {
        this.comision = comision;
    }

    @Override
    public String toString() {
        return "EmpleadoVentas{" +
                "totalVentas=" + totalVentas +
                ", comision=" + comision +
                '}';
    }

    public void mostrarinfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Salario base: " + salarioBase);
        System.out.println("Comision: " + comision);
        System.out.println("Total de ventas: " + totalVentas);
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (totalVentas * comision);

    }




}
