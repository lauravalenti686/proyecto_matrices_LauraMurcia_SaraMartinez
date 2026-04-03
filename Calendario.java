import java.util.ArrayList;

class Calendario {

    ArrayList<String> citas = new ArrayList<String>();

    void agendarCita(String fecha, String hora, String paciente, String doctor) {
        String cita = "Fecha: " + fecha + " Hora: " + hora +
                      " Paciente: " + paciente +
                      " Doctor: " + doctor;
        citas.add(cita);
    }

    void doctorDisponible() {
        System.out.println("Doctor disponible");
    }

    void verCitas() {
        for (String c : citas) {
            System.out.println(c);
        }
    }
}