package cl.untec.biblioteca.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cl.untec.biblioteca.dao.LibroDAO;
import cl.untec.biblioteca.model.Libro;

@WebServlet("/libros")
public class LibroServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("editar".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            Libro libro = libroDAO.obtenerLibroPorId(id);

            request.setAttribute("libro", libro);

            request.getRequestDispatcher("/views/libros/editarLibro.jsp")
                    .forward(request, response);

        } 
        else if ("eliminar".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            libroDAO.eliminarLibro(id);

            response.sendRedirect("libros");

        } 
        else {

            List<Libro> libros = libroDAO.listarLibros();

            request.setAttribute("libros", libros);

            request.getRequestDispatcher("/views/libros/listaLibros.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("actualizar".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            String titulo = request.getParameter("titulo");
            String autor = request.getParameter("autor");

            Libro libro = new Libro();

            libro.setId(id);
            libro.setTitulo(titulo);
            libro.setAutor(autor);

            libroDAO.actualizarLibro(libro);

        } 
        else {

            String titulo = request.getParameter("titulo");
            String autor = request.getParameter("autor");

            Libro libro = new Libro();

            libro.setTitulo(titulo);
            libro.setAutor(autor);

            libroDAO.agregarLibro(libro);
        }

        response.sendRedirect("libros");
    }
}
