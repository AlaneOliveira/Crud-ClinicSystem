package controles;

import classes.Paciente;
import repositorios.RepositorioPaciente;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "Pacientes", urlPatterns = {"/Pacientes"})
public class CadastroPaciente extends HttpServlet { // Nome da classe Pacientes para consistência

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cpf = request.getParameter("cpf");
        String op = request.getParameter("op");

        // 1. Lógica para DELETAR
        if (op != null && op.equals("deletar") && cpf != null) {
            RepositorioPaciente.deletar(cpf);
            
            // Redireciona para evitar re-submissão e limpa a URL (PRG)
            response.sendRedirect("Pacientes");
            return;
        }

        // 2. Lógica para ALTERAR (HTML gerado aqui - Servlet Puro)
        if (op != null && op.equals("alterar") && cpf != null) {
            Paciente p = RepositorioPaciente.ler(cpf);

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Alterar Paciente</h1>");
                out.println("<a href='Pacientes'>voltar</a><br/>");
                out.println("<form method='post' action='Pacientes'>"); // POST para o próprio Servlet
                out.println("<input type='hidden' name='op' value='alterar'/>");
                out.println("CPF: <input type='text' name='cpf' value='" + p.getCpf() + "' readonly/><br/>");
                out.println("Nome: <input type='text' name='nome' value='" + p.getNome() + "'/><br/>");
                out.println("Contato: <input type='text' name='contato' value='" + p.getContato() + "'/><br/>");
                out.println("Plano de Saúde: <input type='text' name='planoSaude' value='" + p.getPlanoSaude() + "'/><br/>");
                out.println("<button>Alterar</button>");
                out.println("</form>");
            }
            return;
        }

        // 3. Lógica para EXIBIR DETALHES (Se 'cpf' vier sem 'op')
        if (cpf != null) {
            Paciente p = RepositorioPaciente.ler(cpf);

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Dados do Paciente</h1>");
                out.println("<a href='Pacientes'>voltar</a><br/>");
                out.println("CPF: " + p.getCpf() + "<br/>");
                out.println("Nome: " + p.getNome() + "<br/>");
                out.println("Contato: " + p.getContato() + "<br/>");
                out.println("Plano de Saúde: " + p.getPlanoSaude() + "<br/>");
            }
            return;
        }

        // 4. Lógica para LISTAR TODOS (Ação Padrão)
        List<Paciente> pacientes = RepositorioPaciente.lerTudo();

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h1>Pacientes cadastrados</h1>");
            out.println("<a href='paciente.jsp'>Cadastrar novo paciente</a><br/>");
            out.println("<a href='index.html'>voltar para o index</a><br/>");
            out.println("<table border='1'>");
            out.println("<tr><td>CPF</td><td>Nome</td><td>Contato</td><td>PlanoSaude</td><td>Ações</td></tr>");

            for (Paciente p : pacientes) {
                out.println("<tr>");
                out.println("<td>" + p.getCpf() + "</td>");
                out.println("<td>" + p.getNome() + "</td>");
                out.println("<td>" + p.getContato() + "</td>");
                out.println("<td>" + p.getPlanoSaude() + "</td>");
                out.println("<td>"
                        + "<a href='Pacientes?cpf=" + p.getCpf() + "'>detalhe</a> "
                        + "<a href='Pacientes?cpf=" + p.getCpf() + "&op=alterar'>alterar</a> "
                        + "<a href='Pacientes?cpf=" + p.getCpf() + "&op=deletar'>deletar</a>"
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

        String cpf = request.getParameter("cpf");
        String nome = request.getParameter("nome");
        String contato = request.getParameter("contato");
        String planoSaude = request.getParameter("planoSaude");

        Paciente p = new Paciente(cpf, nome, contato, planoSaude);

        if (op != null && op.equals("alterar")) {
            RepositorioPaciente.atualizar(p);
        } else {
            RepositorioPaciente.inserir(p);
        }

        // Redireciona para o GET de listagem, para mostrar o resultado e limpar o POST
        response.sendRedirect("Pacientes");
    }
}