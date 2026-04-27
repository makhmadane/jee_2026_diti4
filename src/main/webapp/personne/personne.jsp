<%@include file="../header.jsp" %>
<%@page import="java.util.*, sn.diti4_2026_jee.dto.PersonneDTO" %>

<%
    List<PersonneDTO> list = (List<PersonneDTO>) request.getAttribute("personnes");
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
            for (PersonneDTO p : list) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNom() %></td>
            <td><%= p.getPrenom() %></td>
            <td><%= p.getAge() %></td>
            <td><%= p.getTypeLibelle() != null ? p.getTypeLibelle() : "-" %></td>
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
