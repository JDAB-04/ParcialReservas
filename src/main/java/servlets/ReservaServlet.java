package servlets;
 
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
 
public class ReservaServlet extends HttpServlet {
    // Lista para almacenar las reservas 
    private static final List<Reserva> reservas = new ArrayList<>();
    
    // Método para acceder a la lista desde otros servlets 
    public static List<Reserva> getReservas() {
        return reservas;
    }
 
    // Maneja las peticiones POST provenientes del formulario de reserva
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        // Obtiene los parámetros enviados desde el formulario HTML
        String nombre = request.getParameter("nombre");
        String fecha = request.getParameter("fecha");
        String espacio = request.getParameter("espacio");
        String duracionStr = request.getParameter("duracion");
 
        // Validación de campos
        if (nombre == null || fecha == null || espacio == null || duracionStr == null ||
            nombre.isEmpty() || fecha.isEmpty() || espacio.isEmpty() || duracionStr.isEmpty()) {
            request.setAttribute("error", "Todos los campos deben ser completados.");
            request.getRequestDispatcher("/reservas.jsp").forward(request, response);
            return;
        }
        
        // Validación de tiempo para la reserva
        int duracion;
        try {
            duracion = Integer.parseInt(duracionStr);
            if (duracion <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            request.setAttribute("error", "La duración debe ser un número válido.");
            request.getRequestDispatcher("/reservas.jsp").forward(request, response);
            return;
        }
 
        Reserva reserva = new Reserva(nombre, fecha, espacio, duracion);
        reservas.add(reserva);
        
         // Mensaje de acción realizada
        request.setAttribute("mensaje", "Reserva realizada correctamente.");
        request.setAttribute("reserva", reserva);
        request.setAttribute("listaReservas", reservas);
        request.getRequestDispatcher("/reservas.jsp").forward(request, response);
    }
}