<%@include file="../header.jsp" %>
<%@page import="java.util.*, sn.diti4_2026_jee.dto.TypeDTO" %>

<%
    List<TypeDTO> types = (List<TypeDTO>) request.getAttribute("types");
%>
<div class="container">
    <form action="?action=savePersonne" method="post">
        <label for="nom">Nom</label>
        <input type="text" name="nom" id="nom" class="form-control">

        <label for="prenom">Prenom</label>
        <input type="text" name="prenom" id="prenom" class="form-control">

        <label for="age">Age</label>
        <input type="number" name="age" id="age" class="form-control">

        <label for="typeId">Type</label>
        <select name="typeId" id="typeId" class="form-control">
            <option value="">-- Sélectionner un type --</option>
            <%
                for (TypeDTO t : types) {
            %>
            <option value="<%= t.getId() %>"><%= t.getLibelle() %></option>
            <%
                }
            %>
        </select>
        <br>
        <button type="submit" class="btn btn-success">Save</button>
        <a href="?action=" class="btn btn-secondary">Annuler</a>
    </form>
</div>
