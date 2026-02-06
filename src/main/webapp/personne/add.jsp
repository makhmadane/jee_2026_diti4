<%@include file="../header.jsp" %>
<div class="container">
    <form action="?action=savePersonne" method="post">
        <label for="">Nom</label>
        <input type="text" name="nom" id="" class="form-control">
        <label for="">Prenom</label>
        <input type="text" name="prenom" id="" class="form-control">
        <label for="">Age</label>
        <input type="number" name="age" id="" class="form-control">
        <br>
        <button type="submit" class="btn btn-success">Save</button>
    </form>
</div>

