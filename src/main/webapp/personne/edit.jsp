<%@include file="../header.jsp" %>
<%@page import="java.util.*, sn.diti4_2026_jee.dto.PersonneDTO, sn.diti4_2026_jee.dto.TypeDTO" %>

<%
    PersonneDTO p = (PersonneDTO) request.getAttribute("personne");
    List<TypeDTO> types = (List<TypeDTO>) request.getAttribute("types");
%>
<div class="container">
    <form action="?action=editPersonne" method="post">
        <input type="hidden" name="id" value="<%= p.getId() %>">

        <label for="nom">Nom</label>
        <input type="text" name="nom" id="nom" class="form-control" value="<%= p.getNom() %>">

        <label for="prenom">Prenom</label>
        <input type="text" name="prenom" id="prenom" class="form-control" value="<%= p.getPrenom() %>">

        <label for="age">Age</label>
        <input type="text" name="age" id="age" class="form-control" value="<%= p.getAge() %>">

        <label for="typeId">Type</label>
        <select name="typeId" id="typeId" class="form-control">
            <option value="">-- Sélectionner un type --</option>
            <%
                for (TypeDTO t : types) {
                    boolean selected = p.getTypeId() == t.getId();
            %>
            <option value="<%= t.getId() %>" <%= selected ? "selected" : "" %>><%= t.getLibelle() %></option>
            <%
                }
            %>
        </select>
        <br>
        <button type="submit" class="btn btn-success">Update</button>
        <a href="?action=" class="btn btn-secondary">Annuler</a>
    </form>
</div>
