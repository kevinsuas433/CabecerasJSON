package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/productojson")
public class ProductoJsonServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            // Leer el archivo JSON
            InputStream inputStream = getServletContext().getResourceAsStream("/WEB-INF/Productos.json");

            out.print("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<title>Productos con archivo JSON</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Datos de Productos en JSON</h1>");
            out.println("<p><a href=\"" + req.getContextPath() + "/productos.html" + "\">Volver a productos</a></p>");

            if (inputStream != null) {
                String jsonContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

                try {
                    JSONArray jsonArray = new JSONArray(jsonContent);

                    out.println("<table>");
                    out.println("<tr>");
                    out.println("<th>ID</th>");
                    out.println("<th>Nombre</th>");
                    out.println("<th>Tipo</th>");
                    out.println("<th>Precio</th>");
                    out.println("</tr>");

                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject producto = jsonArray.getJSONObject(i);
                        out.println("<tr>");
                        out.println("<td>" + producto.getLong("id") + "</td>");
                        out.println("<td>" + producto.getString("nombre") + "</td>");
                        out.println("<td>" + producto.getString("tipo") + "</td>");
                        out.println("<td>" + producto.getDouble("precio") + "</td>");
                        out.println("</tr>");
                    }

                    out.println("</table>");

                } catch (Exception e) {
                    out.println("<p style='color: red;'>Error al parsear el JSON: " + e.getMessage() + "</p>");
                    out.println("<pre>" + jsonContent + "</pre>");
                }

            } else {
                out.println("<p style='color: red;'>Error: Archivo JSON no encontrado</p>");
            }

            out.println("</body>");
            out.println("</html>");
        }
    }
}
