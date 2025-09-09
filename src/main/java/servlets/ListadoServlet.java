package servlets;
 
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
 
public class ListadoServlet extends HttpServlet {
    //Maneja la petición GET para el listado de las reservas
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //Lista para ver las reservas
        List<Reserva> lista = ReservaServlet.getReservas();
        request.setAttribute("listaReservas", lista);
        request.getRequestDispatcher("/reservas.jsp").forward(request, response);
    }
}