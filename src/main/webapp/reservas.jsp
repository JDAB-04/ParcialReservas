<%@ page import="servlets.Reserva" %>
<%@ page import="java.util.List" %>

<html>
    <head>
        <title>Reservas</title>
        <link rel="stylesheet" href="styles.css"> <!-- usa el mismo archivo -->
    </head>
    <body>
        <h1>Reservas del Coworking</h1>

        <% String error = (String) request.getAttribute("error");
           String mensaje = (String) request.getAttribute("mensaje");
           Reserva reserva = (Reserva) request.getAttribute("reserva");
        %>

        <% if (error != null) { %>
            <p class="mensaje-error"><%= error %></p>
        <% } else if (mensaje != null && reserva != null) { %>
            <p class="mensaje-exito"><%= mensaje %></p>
            <div class="detalle-reserva">
                <strong>Usuario:</strong> <%= reserva.getNombreUsuario() %><br>
                <strong>Fecha:</strong> <%= reserva.getFecha() %><br>
                <strong>Espacio:</strong> <%= reserva.getEspacio() %><br>
                <strong>Duración:</strong> <%= reserva.getDuracion() %> horas
            </div>
        <% } %>

        <hr>

        <h2>Lista de Reservas</h2>

        <%
            List<Reserva> lista = (List<Reserva>) request.getAttribute("listaReservas");
            if (lista != null && !lista.isEmpty()) {
        %>
        <table class="tabla-reservas">
            <thead>
                <tr>
                    <th>Usuario</th>
                    <th>Fecha</th>
                    <th>Espacio</th>
                    <th>Duración</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
            <% for (Reserva r : lista) { %>
                <tr>
                    <td><%= r.getNombreUsuario() %></td>
                    <td><%= r.getFecha() %></td>
                    <td><%= r.getEspacio() %></td>
                    <td><%= r.getDuracion() %> horas</td>
                    <td>
                        <form action="eliminarReserva" method="post">
                            <input type="hidden" name="id" value="<%= r.getId() %>">
                            <button type="submit" class="btn-eliminar">Eliminar</button>
                        </form>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
        <% } else { %>
            <p>No hay reservas registradas.</p>
        <% } %>

        <br><br>
        <a href="index.html" class="link-volver">Volver al formulario</a>
    </body>
</html>
