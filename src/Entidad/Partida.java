package entidad;

import java.time.LocalDateTime;

// Esta clase representa una partida jugada
public class Partida {
    private int id;
    private int jugadorId;
    private String nivel;
    private int intentos;
    private int tiempo;
    private LocalDateTime fecha;

    // Constructor vacío pa buenas practicas
    public Partida() {
    }

    // Constructor
    public Partida(int id, int jugadorId, String nivel, int intentos, int tiempo, LocalDateTime fecha) {
        this.id = id;
        this.jugadorId = jugadorId;
        this.nivel = nivel;
        this.intentos = intentos;
        this.tiempo = tiempo;
        this.fecha = fecha;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getJugadorId() { return jugadorId; }
    public void setJugadorId(int jugadorId) { this.jugadorId = jugadorId; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public int getIntentos() { return intentos; }
    public void setIntentos(int intentos) { this.intentos = intentos; }

    public int getTiempo() { return tiempo; }
    public void setTiempo(int tiempo) { this.tiempo = tiempo; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    @Override
    public String toString() {
        return "Partida{" +
                "id=" + id +
                ", jugadorId=" + jugadorId +
                ", nivel='" + nivel + '\'' +
                ", intentos=" + intentos +
                ", tiempo=" + tiempo +
                ", fecha=" + fecha +
                '}';
    }
}