package servlets;

public class Reserva {
    //Atributos para la clase de la reserva
    private String nombreUsuario;
    private String fecha;
    private String espacio;
    private int duracion;
    private int id;
    private static int contador = 0;
    
    //Consructor para los atributos
    public Reserva(String nombreUsuario, String fecha, String espacio, int duracion) {
        this.nombreUsuario = nombreUsuario;
        this.fecha = fecha;
        this.espacio = espacio;
        this.duracion = duracion;
        this.id = contador++;
    }
    
    //Getters y setter para el manejo de la información
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getFecha() {
        return fecha;
    }

    public String getEspacio() {
        return espacio;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getId() {
        return id;
    }
}
