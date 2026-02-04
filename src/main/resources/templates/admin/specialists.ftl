<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Specialists</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
</head>
<body>
<div class="container">
    <h1>Specialists</h1>
    <a href="/admin/add-specialist" class="btn btn-primary mb-3">Add Specialist</a>
    <table class="table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Expertise</th>
            <th>Phone</th>
        </tr>
        </thead>
        <tbody>
        <#list specialists as specialist>
            <tr>
                <td>${specialist.id}</td>
                <td>${specialist.name}</td>
                <td>${specialist.expertise}</td>
                <td>${specialist.phone}</td>
            </tr>
        </#list>
        </tbody>
    </table>
</div>
</body>
</html>
