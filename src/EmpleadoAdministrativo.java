public class EmpleadoAdministrativo extends Empleado{

    private double bonificaion;


    public EmpleadoAdministrativo() {
    }

    public EmpleadoAdministrativo(String nombre, int edad, double salarioBase, double bonificaion) {
        super(nombre, edad, salarioBase);
        this.bonificaion = bonificaion;

    }

    public double getBonificaion() {
        return bonificaion;
    }

    public void setBonificaion(double bonificaion) {
        this.bonificaion = bonificaion;
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoAdministrativo" +
                "bonificaion=" + bonificaion +
                '}';
    }

    public void mostrarInfor(){

        System.out.println("nombre: " + nombre);
        System.out.println("edad: " + edad);
        System.out.println("Salario: " + salarioBase);



    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + bonificaion;
    }
















}
