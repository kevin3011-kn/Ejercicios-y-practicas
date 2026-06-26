<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*, javax.sql.*"%>
<%@page import="javax.servlet.http.*"%>
<%@page import="Controlador.Conexion"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Perfil - Chef en Casa</title>
    <link rel="icon" type="image/png" href="img/logo.jpeg">
    <link href="css/menu2.css" type="text/css" rel="stylesheet" />
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.menu.css' rel='stylesheet'>
    <style>
        /* Estilos específicos para la tabla */
        .profile-container {
            max-width: 1200px;
            margin: 20px auto;
            background-color: #0000;
            padding: 50px;
            border-radius: 20px;
            box-shadow: 0 0 40px rgba(2, 2, 2, 2);
        }
        .profile-container table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 40px;
        }
        .profile-container th, .profile-container td {
            padding: 0px;
            border-bottom: 0px solid #ddd;
        }
        .profile-container th {
            background-color: #f2f2f2;
            text-align: left;
            color: #555;
        }
        .profile-container td {
            text-align: left;
        }
    </style>
</head>
<body>
    <header>
        <img src="img/chefencasa.png" alt="Logo" class="logo">
        <nav>
            <ul>
                <li><a href="menu.jsp">Inicio</a></li>
                <li><a href="#">Recetas</a>
                    <ul>
                        <li><a href="vegana.jsp">Recetas Veganas</a></li>
                        <li><a href="vegetariana.jsp">Recetas Vegetarianas</a></li>
                        <li><a href="omnivoras.jsp">Recetas Omnívoras</a></li>
                        <li><a href="postres.jsp">Postres</a></li>
                    </ul>
                </li>
                <li><a href="perfil.jsp">Perfil</a></li>
                <li><a href="carrito.jsp"><box-icon type='solid' name='cart'></box-icon> Mi Carrito</a></li>
                <li><a href="index.jsp">Cerrar Sesión</a></li>
            </ul>
        </nav>
    </header>

    <main>
        <h1>Bienvenido a Chef en Casa</h1>
        <p>Aquí están tus datos de Chef en Casa.</p>

        <div class="profile-container">
            <table>
                <tr>
                    <th style="background-color: #00bfa6; color: #fff;">Datos</th>
                    <th style="background-color: #00bfa6; color: #fff;">Datos Registrados</th>
                </tr>
                <%
                    String usuario = (String) session.getAttribute("usuario");

                    if (usuario == null) {
                        response.sendRedirect("index.jsp");
                        return;
                    }

                    Connection con = null;
                    PreparedStatement pst = null;
                    ResultSet rs = null;

                    try {
                        Conexion conexion = new Conexion();
                        con = conexion.getConexion();
                        String sql = "SELECT * FROM usuarios WHERE usuario = ?";
                        pst = con.prepareStatement(sql);
                        pst.setString(1, usuario);
                        rs = pst.executeQuery();

                        if (rs.next()) {
                %>
                            <tr>
                                <td>Nombre de usuario:</td>
                                <td><%= rs.getString("usuario") %></td>
                            </tr>
                            <tr>
                                <td>Correo electrónico:</td>
                                <td><%= rs.getString("email") %></td>
                            </tr>
                            <tr>
                                <td>Nombre:</td>
                                <td><%= rs.getString("nombre") %></td>
                            </tr>
                            <tr>
                                <td>Apellido:</td>
                                <td><%= rs.getString("apellido") %></td>
                            </tr>
                            <tr>
                                <td>Número de teléfono:</td>
                                <td><%= rs.getString("telefono") %></td>
                            </tr>
                            <tr>
                                <td>Fecha de nacimiento:</td>
                                <td><%= rs.getString("fecha_nacimiento") %></td>
                            </tr>
                            <tr>
                                <td>Edad:</td>
                                <td><%= rs.getInt("edad") %></td>
                            </tr>
                <%
                        } else {
                            out.println("<tr><td colspan='2'>Error: No se encontraron datos del usuario.</td></tr>");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        out.println("<tr><td colspan='2'>Error: " + e.getMessage() + "</td></tr>");
                    } finally {
                        try {
                            if (rs != null) rs.close();
                            if (pst != null) pst.close();
                            if (con != null) con.close();
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                %>
            </table>
        </div>
    </main>

    <footer>
        <p>&copy; 2024 Chef en Casa. Todos los derechos reservados.</p>
    </footer>
</body>
</html>
