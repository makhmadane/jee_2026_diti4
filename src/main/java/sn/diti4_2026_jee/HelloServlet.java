package sn.diti4_2026_jee;

import java.io.*;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import sn.diti4_2026_jee.dao.PersonneRepository;
import sn.diti4_2026_jee.dao.TypeRepository;
import sn.diti4_2026_jee.model.Personne;
import sn.diti4_2026_jee.model.Type;

@WebServlet(name = "helloServlet", value = "/personne")
public class HelloServlet extends HttpServlet {

    private PersonneRepository personneRepository;
    private TypeRepository typeRepository;

    public void init() {
        personneRepository = new PersonneRepository();
        typeRepository = new TypeRepository();
    }



    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String action = request.getParameter("action") != null ? request.getParameter("action") : "" ;
        RequestDispatcher  dispatcher;
        int id;

        switch (action) {
            case "addPersonne":
                request.setAttribute("types", typeRepository.getAll());
                dispatcher = request.getRequestDispatcher("personne/add.jsp");
                dispatcher.forward(request, response);
                break;
            case "deletePersonne":
                id = Integer.parseInt(request.getParameter("id"));
                personneRepository.delete(id);
                response.sendRedirect("?action=");
                break;
            case "updatePersonne":
                id = Integer.parseInt(request.getParameter("id"));
                Personne personne = personneRepository.getById(id);
                request.setAttribute("personne", personne);
                request.setAttribute("types", typeRepository.getAll());
                dispatcher = request.getRequestDispatcher("personne/edit.jsp");
                dispatcher.forward(request, response);

            default:
                List<Personne> personnes = personneRepository.getAll();  //model
                request.setAttribute("personnes", personnes);
                dispatcher =  request.getRequestDispatcher("personne/personne.jsp");
                dispatcher.forward(request,response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action") != null ? req.getParameter("action") : "" ;
        RequestDispatcher  dispatcher;

           switch (action) {
               case "savePersonne":
                   Personne personne = new Personne();
                   personne.setNom(req.getParameter("nom"));
                   personne.setPrenom(req.getParameter("prenom"));
                   personne.setAge(Integer.parseInt(req.getParameter("age")));
                   String typeIdSave = req.getParameter("typeId");
                   if (typeIdSave != null && !typeIdSave.isEmpty()) {
                       personne.setType(typeRepository.getById(Integer.parseInt(typeIdSave)));
                   }
                   this.personneRepository.add(personne);
                   resp.sendRedirect("?action=");
                   break;
               case "editPersonne":
                   int id = Integer.parseInt(req.getParameter("id"));
                   Personne personne1 = this.personneRepository.getById(id);
                   personne1.setNom(req.getParameter("nom"));
                   personne1.setPrenom(req.getParameter("prenom"));
                   personne1.setAge(Integer.parseInt(req.getParameter("age")));
                   String typeIdEdit = req.getParameter("typeId");
                   if (typeIdEdit != null && !typeIdEdit.isEmpty()) {
                       personne1.setType(typeRepository.getById(Integer.parseInt(typeIdEdit)));
                   }
                   this.personneRepository.update(personne1);
                   resp.sendRedirect("?action=");
                   break;
           }

    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPut(req, resp);
    }

    public void destroy() {
    }
}