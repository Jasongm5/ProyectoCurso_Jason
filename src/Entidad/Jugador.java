package Entidad;
import java.time.LocalDateTime; // para guardar la fecha


    // Esta clase representa un jugador
    public class Jugador {
        private int id;
        private String nombre;
        private LocalDateTime fechaRegistro;

        // Constructor vacío pa buenas practicas
        public Jugador() {
        }

        // Constructor
        public Jugador(int id, String nombre, LocalDateTime fechaRegistro) {
            this.id = id;
            this.nombre = nombre;
            this.fechaRegistro = fechaRegistro;
        }

        // Getter y Setter
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public LocalDateTime getFechaRegistro() {
            return fechaRegistro;
        }

        public void setFechaRegistro(LocalDateTime fechaRegistro) {
            this.fechaRegistro = fechaRegistro;
        }

        // Metodo pa mostrar el jugador(Gracias chat, no sabia como hacerlo)
        @Override
        public String toString() {
            return "Jugador{" +
                    "id=" + id +
                    ", nombre='" + nombre + '\'' +
                    ", fechaRegistro=" + fechaRegistro +
                    '}';
        }
    }

