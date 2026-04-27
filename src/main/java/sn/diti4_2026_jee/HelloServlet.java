package sn.diti4_2026_jee;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sn.diti4_2026_jee.dto.PersonneDTO;
import sn.diti4_2026_jee.service.PersonneService;
import sn.diti4_2026_jee.service.TypeService;

import java.io.IOException;

@WebServlet(name = "helloServlet", value = "/personne")
public class HelloServlet extends HttpServlet {

    private PersonneService personneService;
    private TypeService typeService;

    public void init() {
        personneService = new PersonneService();
        typeService = new TypeService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action") != null ? request.getParameter("action") : "";
        RequestDispatcher dispatcher;

        switch (action) {
            case "addPersonne":
                request.setAttribute("types", typeService.getAll());
                dispatcher = request.getRequestDispatcher("personne/add.jsp");
                dispatcher.forward(request, response);
                break;
            case "deletePersonne":
                personneService.delete(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect("?action=");
                break;
            case "updatePersonne":
                request.setAttribute("personne", personneService.getById(Integer.parseInt(request.getParameter("id"))));
                request.setAttribute("types", typeService.getAll());
                dispatcher = request.getRequestDispatcher("personne/edit.jsp");
                dispatcher.forward(request, response);
                break;
            default:
                request.setAttribute("personnes", personneService.getAll());
                dispatcher = request.getRequestDispatcher("personne/personne.jsp");
                dispatcher.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action") != null ? req.getParameter("action") : "";

        switch (action) {
            case "savePersonne":
                PersonneDTO dto = new PersonneDTO();
                dto.setNom(req.getParameter("nom"));
                dto.setPrenom(req.getParameter("prenom"));
                dto.setAge(Integer.parseInt(req.getParameter("age")));
                String typeIdSave = req.getParameter("typeId");
                if (typeIdSave != null && !typeIdSave.isEmpty()) {
                    dto.setTypeId(Integer.parseInt(typeIdSave));
                }
                personneService.add(dto);
                resp.sendRedirect("?action=");
                break;
            case "editPersonne":
                PersonneDTO editDto = new PersonneDTO();
                editDto.setId(Integer.parseInt(req.getParameter("id")));
                editDto.setNom(req.getParameter("nom"));
                editDto.setPrenom(req.getParameter("prenom"));
                editDto.setAge(Integer.parseInt(req.getParameter("age")));
                String typeIdEdit = req.getParameter("typeId");
                if (typeIdEdit != null && !typeIdEdit.isEmpty()) {
                    editDto.setTypeId(Integer.parseInt(typeIdEdit));
                }
                personneService.update(editDto);
                resp.sendRedirect("?action=");
                break;
        }
    }

    public void destroy() {
    }
}
