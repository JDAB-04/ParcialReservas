package servlets;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Iterator;

public class EliminarServlet extends HttpServlet {
    //Maneja la petición POST para eliminar una reserva específica
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtiene el parámetro "id" que se envía desde el formulario en el JSP
        String idStr = request.getParameter("id");
        
        // Valida que el id no sea nulo
        if (idStr != null) {
            try {
                // Convierte el id recibido como String a un entero
                int id = Integer.parseInt(idStr);

                // Obtiene la lista de reservas realizadas
                Iterator<Reserva> iterator = ReservaServlet.getReservas().iterator();

                // Recorre la lista buscando la reserva con el id indicado
                while (iterator.hasNext()) {
                    if (iterator.next().getId() == id) {
                        // Si encuentra la reserva, la elimina de la lista
                        iterator.remove();
                        break;
                    }
                }
            } catch (NumberFormatException ignored) {
                // Si el id no es un número válido, se ignora el error
            }
        }

        // Redirige nuevamente al listado de reservas para ver los cambios
        response.sendRedirect("listaReservas");
    }
}
