<%-- cadastropaciente.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastro de Paciente</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="text-center mb-4">
            <h1>Cadastro de Paciente</h1>
            <a href="Pacientes" class="btn btn-outline-primary btn-sm mt-2">Ver todos os pacientes</a>
        </div>

        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <form method="post" action="Pacientes">
                            <div class="mb-3">
                                <label for="cpf" class="form-label">CPF</label>
                                <input type="number" class="form-control" id="cpf" name="cpf" required>
                            </div>

                            <div class="mb-3">
                                <label for="nome" class="form-label">Nome</label>
                                <input type="text" class="form-control" id="nome" name="nome" required>
                            </div>

                            <div class="mb-3">
                                <label for="contato" class="form-label">Contato</label>
                                <input type="number" class="form-control" id="contato" name="contato" required>
                            </div>

                            <div class="mb-3">
                                <label for="planoSaude" class="form-label">Plano de Saúde</label>
                                <input type="text" class="form-control" id="planoSaude" name="planoSaude" required>
                            </div>

                            <button type="submit" class="btn btn-primary w-100">Cadastrar</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
