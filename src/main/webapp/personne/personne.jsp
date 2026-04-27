<%@include file="../header.jsp" %>
<%@page import="java.util.*, sn.diti4_2026_jee.model.Personne" %>

<%
    List<Personne> list = (List<Personne>) request.getAttribute("personnes");
%>

<div class="container">
    <a href="?action=addPersonne" class="mt-5 btn btn-success">Ajouter</a>
    <table class="table table-striped mt-5">
        <tr>
            <th>Id</th>
            <th>Nom</th>
            <th>Prenom</th>
            <th>Age</th>
            <th>Type</th>
            <th>Options</th>
        </tr>
        <%
            for (Personne p : list) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNom() %></td>
            <td><%= p.getPrenom() %></td>
            <td><%= p.getAge() %></td>
            <td><%= p.getType() != null ? p.getType().getLibelle() : "-" %></td>
            <td>
                <a class="btn btn-danger" href="?action=deletePersonne&id=<%= p.getId() %>">Delete</a>
                <a class="btn btn-primary" href="?action=updatePersonne&id=<%= p.getId() %>">Update</a>
            </td>
        </tr>
        <%
            }
        %>
    </table>
</div>
