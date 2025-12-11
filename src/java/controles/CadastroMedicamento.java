package controles;

import classes.Medicamento;
import repositorios.RepositorioMedicamento;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "Medicamentos", urlPatterns = {"/Medicamentos"})
public class CadastroMedicamento extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigoParam = request.getParameter("codigo");
        String op = request.getParameter("op");

        // Variável para armazenar o código como int, se for necessário
        int codigo = -1;
        if (codigoParam != null) {
            try {
                codigo = Integer.parseInt(codigoParam);
            } catch (NumberFormatException e) {
                // Se não for um número, redirecionamos (como Paciente faria se CPF fosse inválido)
                response.sendRedirect("Medicamentos");
                return;
            }
        }

        // 1. Lógica para DELETAR
        if (op != null && op.equals("deletar") && codigoParam != null) {
            RepositorioMedicamento.deletar(codigo);

            // Redireciona para evitar re-submissão e limpa a URL (PRG)
            response.sendRedirect("Medicamentos");
            return;
        }

        // 2. Lógica para ALTERAR (HTML gerado aqui - Servlet Puro)
        if (op != null && op.equals("alterar") && codigoParam != null) {
            Medicamento m = RepositorioMedicamento.ler(codigo);

            // Tratamento de Null
            if (m == null) {
                response.sendRedirect("Medicamentos");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Alterar Medicamento</h1>");
                // Link do Bootstrap 5
                out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>");
                out.println("</head>");
                out.println("<body class='container mt-4'>");
                out.println("<a href='Medicamentos'>voltar</a><br/>");
                out.println("<form method='post' action='Medicamentos'>");
                out.println("<input type='hidden' name='op' value='alterar'/>");
                out.println("Código: <input type='text' name='codigo' value='" + m.getCodigo() + "' readonly/><br/>");
                out.println("Nome: <input type='text' name='nome' value='" + m.getNome() + "'/><br/>");
                out.println("Dosagem: <input type='number' name='dosagem' value='" + m.getDosagem() + "'/><br/>");
                out.println("Tipo de Dosagem: <input type='text' name='tipoDosagem' value='" + m.getTipoDosagem() + "'/><br/>");
                out.println("Descrição: <input type='text' name='descricao' value='" + m.getDescricao() + "'/><br/>");
                out.println("Observação: <input type='text' name='observacao' value='" + m.getObservacao() + "'/><br/>");
                out.println("<button>Alterar</button>");
                out.println("</form>");
            }
            return;
        }

        // 3. Lógica para EXIBIR DETALHES (Se 'codigo' vier sem 'op')
        if (codigoParam != null) {
            Medicamento m = RepositorioMedicamento.ler(codigo);

            // Tratamento de Null
            if (m == null) {
                response.sendRedirect("Medicamentos");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Dados do Medicamento</h1>");
                out.println("<a href='Medicamentos'>voltar</a><br/>");
                out.println("Código: " + m.getCodigo() + "<br/>");
                out.println("Nome: " + m.getNome() + "<br/>");
                out.println("Dosagem: " + m.getDosagem() + "<br/>");
                out.println("Tipo de Dosagem: " + m.getTipoDosagem() + "<br/>");
                out.println("Descrição: " + m.getDescricao() + "<br/>");
                out.println("Observação: " + m.getObservacao() + "<br/>");
            }
            return;
        }

        // 4. Lógica para LISTAR TODOS (Ação Padrão)
        List<Medicamento> medicamentos = RepositorioMedicamento.lerTudo();

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h1>Medicamentos cadastrados</h1>");
            out.println("<a href='medicamento.jsp'>Cadastrar novo medicamento</a><br/>");
            out.println("<a href='index.html'>voltar para o index</a><br/>");
            out.println("<table border='1'>");
            out.println("<tr><td>Código</td><td>Nome</td><td>Dosagem</td><td>Tipo</td><td>Descrição</td><td>Observação</td><td>Ações</td></tr>");

            for (Medicamento m : medicamentos) {
                out.println("<tr>");
                out.println("<td>" + m.getCodigo() + "</td>");
                out.println("<td>" + m.getNome() + "</td>");
                out.println("<td>" + m.getDosagem() + "</td>");
                out.println("<td>" + m.getTipoDosagem() + "</td>");
                out.println("<td>" + m.getDescricao() + "</td>");
                out.println("<td>" + m.getObservacao() + "</td>");
                out.println("<td>"
                        + "<a href='Medicamentos?codigo=" + m.getCodigo() + "'>detalhe</a> "
                        + "<a href='Medicamentos?codigo=" + m.getCodigo() + "&op=alterar'>alterar</a> "
                        + "<a href='Medicamentos?codigo=" + m.getCodigo() + "&op=deletar'>deletar</a>"
                        + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        // Conversão de parâmetros (int necessário para o construtor do Medicamento)
        int codigo;
        int dosagem;

        try {
            codigo = Integer.parseInt(request.getParameter("codigo"));
            dosagem = Integer.parseInt(request.getParameter("dosagem"));
        } catch (NumberFormatException e) {
            response.sendRedirect("Medicamentos");
            return;
        }

        String nome = request.getParameter("nome");
        String tipoDosagem = request.getParameter("tipoDosagem");
        String descricao = request.getParameter("descricao");
        String observacao = request.getParameter("observacao");

        // Criação do objeto Medicamento
        Medicamento m = new Medicamento(codigo, nome, dosagem, tipoDosagem, descricao, observacao);

        if (op != null && op.equals("alterar")) {
            RepositorioMedicamento.atualizar(m);
        } else {
            RepositorioMedicamento.inserir(m);
        }

        // Redireciona para o GET de listagem, para mostrar o resultado e limpar o POST (PRG)
        response.sendRedirect("Medicamentos");
    }
}
