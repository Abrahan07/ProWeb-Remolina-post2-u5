package com.ejemplo.servlet;

import com.ejemplo.model.CarritoItem;
import com.ejemplo.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet(name = "CarritoServlet", urlPatterns = {"/carrito"})
public class CarritoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String accion = req.getParameter("accion");
        HttpSession session = req.getSession();

        @SuppressWarnings("unchecked")
        Map<Integer, CarritoItem> carrito =
                (Map<Integer, CarritoItem>) session.getAttribute("carrito");

        if (carrito == null) {
            carrito = new LinkedHashMap<>();
            session.setAttribute("carrito", carrito);
        }

        if ("agregar".equals(accion)) {
            int idProd = Integer.parseInt(req.getParameter("idProducto"));

            // Obtener producto desde CatalogoServlet
            Producto prod = obtenerProducto(idProd);

            if (prod != null) {
                // Si ya existe, incrementa cantidad; si no, lo agrega
                carrito.merge(idProd,
                        new CarritoItem(prod, 1),
                        (existing, nuevo) -> {
                            existing.setCantidad(existing.getCantidad() + 1);
                            return existing;
                        });
            }
        } else if ("limpiar".equals(accion)) {
            carrito.clear();
        }

        // Patrón PRG: redirigir después de POST
        resp.sendRedirect(req.getContextPath() +
                ("verCarrito".equals(accion) ? "/carrito" : "/catalogo"));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        @SuppressWarnings("unchecked")
        Map<Integer, CarritoItem> carrito = session != null ?
                (Map<Integer, CarritoItem>) session.getAttribute("carrito") : null;

        req.setAttribute("items", carrito != null ?
                carrito.values() : Collections.emptyList());

        req.getRequestDispatcher("/WEB-INF/views/carrito.jsp")
                .forward(req, resp);
    }

    // Obtiene un producto del catálogo centralizado en CatalogoServlet
    private Producto obtenerProducto(int id) {
        CatalogoServlet catalogoServlet = (CatalogoServlet) getServletContext()
                .getAttribute("catalogoServlet");

        if (catalogoServlet == null) return null;

        return catalogoServlet.getCatalogo().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}