<%-- cadastropaciente.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastro de Novo Exame</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="text-center mb-4">
            <h1>Cadastro de Novo Exame</h1>
            <a href="Pacientes" class="btn btn-outline-primary btn-sm mt-2">Ver todos os exames</a>
        </div>

        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <form method="post" action="IndicadorExames">
                            <div class="mb-3">
                                <label for="codigo" class="form-label">Código</label>
                                <input type="number" class="form-control" id="codigo" name="codigo" required>
                            </div>

                            <div class="mb-3">
                                <label for="indicador" class="form-label">Indicador</label>
                                <input type="text" class="form-control" id="indicador" name="indicador" required>
                            </div>

                            <div class="mb-3">
                                <label for="descricao" class="form-label">Descrição</label>
                                <input type="text" class="form-control" id="descricao" name="descricao" required>
                            </div>

                            <div class="mb-3">
                                <label for="minValorReferencia" class="form-label">Valor Mínimo de Referência</label>
                                <input type="text" class="form-control" id="minValorReferencia" name="minValorReferencia" required>
                            </div>

                            <div class="mb-3">
                                <label for="maxValorReferencia" class="form-label">Valor Máximo de Referência</label>
                                <input type="text" class="form-control" id="maxValorReferencia" name="maxValorReferencia" required>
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
