import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Sistema Odontologico");

        Paciente p = new Paciente();
        Odontologo o = new Odontologo();
        Asistente a = new Asistente();
        Calendario c = new Calendario();
        HistoriaClinica h = new HistoriaClinica();
        Consultorio con = new Consultorio();

        // DATOS
        System.out.print("Ingrese nombre del paciente: ");
        p.nombre = sc.nextLine();

        System.out.print("Ingrese genero del paciente: ");
        p.genero = sc.nextLine();

        System.out.print("Ingrese telefono del paciente: ");
        p.telefono = sc.nextLine();

        System.out.print("Ingrese nombre del doctor: ");
        o.nombre = sc.nextLine();

        System.out.print("Ingrese especialidad del doctor: ");
        o.especialidad = sc.nextLine();

        System.out.print("Ingrese fecha de la cita: ");
        String fecha = sc.nextLine();

        System.out.print("Ingrese hora de la cita: ");
        String hora = sc.nextLine();

        // CONSULTORIO
        System.out.print("Ingrese nombre del consultorio: ");
        con.nombre = sc.nextLine();

        // HISTORIA CLINICA
        System.out.print("Ingrese diagnostico: ");
        h.diagnostico = sc.nextLine();

        System.out.print("Ingrese tratamiento: ");
        h.tratamiento = sc.nextLine();

        // PROCESO
        p.sacarCita();
        a.agendarCita();

        c.agendarCita(fecha, hora, p.nombre, o.nombre);

        o.crearHistoria();

        // MOSTRAR TODO
        System.out.println("\n--- DATOS REGISTRADOS ---");

        System.out.println("Paciente: " + p.nombre);
        System.out.println("Doctor: " + o.nombre);
        System.out.println("Especialidad: " + o.especialidad);
        System.out.println("Consultorio: " + con.nombre);
        System.out.println("Diagnostico: " + h.diagnostico);
        System.out.println("Tratamiento: " + h.tratamiento);

        System.out.println("\nCitas:");
        c.verCitas();
    }
}