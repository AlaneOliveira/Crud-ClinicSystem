package controles;

import classes.Medico;
import repositorios.RepositorioMedico;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "Medicos", urlPatterns = {"/Medicos"})
public class CadastroMedico extends HttpServlet { // Nome da classe Medicos para consistência

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String crm = request.getParameter("crm");
        String op = request.getParameter("op");

        // 1. Lógica para DELETAR
        if (op != null && op.equals("deletar") && crm != null) {
            RepositorioMedico.deletar(crm);
            
            // Redireciona para evitar re-submissão e limpa a URL (PRG)
            response.sendRedirect("Medicos");
            return;
        }

        // 2. Lógica para ALTERAR (HTML gerado aqui - Servlet Puro)
        if (op != null && op.equals("alterar") && crm != null) {
            Medico m = RepositorioMedico.ler(crm);
            
            // Se o médico não for encontrado, redireciona para a lista
            if (m == null) {
                response.sendRedirect("Medicos");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Alterar Médico</h1>");
                out.println("<a href='Medicos'>voltar</a><br/>");
                out.println("<form method='post' action='Medicos'>"); // POST para o próprio Servlet
                out.println("<input type='hidden' name='op' value='alterar'/>");
                // Campos de Alteração (CRM, Nome, Especialidade, Contato)
                out.println("CRM: <input type='text' name='crm' value='" + m.getCrm() + "' readonly/><br/>");
                out.println("Nome: <input type='text' name='nome' value='" + m.getNome() + "'/><br/>");
                out.println("Especialidade: <input type='text' name='especialidade' value='" + m.getEspecialidade() + "'/><br/>");
                out.println("Contato: <input type='text' name='contato' value='" + m.getContato() + "'/><br/>");
                out.println("<button>Alterar</button>");
                out.println("</form>");
            }
            return;
        }

        // 3. Lógica para EXIBIR DETALHES (Se 'crm' vier sem 'op')
        if (crm != null) {
            Medico m = RepositorioMedico.ler(crm);

            // Se o médico não for encontrado, redireciona para a lista
            if (m == null) {
                response.sendRedirect("Medicos");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Dados do Médico</h1>");
                out.println("<a href='Medicos'>voltar</a><br/>");
                out.println("CRM: " + m.getCrm() + "<br/>");
                out.println("Nome: " + m.getNome() + "<br/>");
                out.println("Especialidade: " + m.getEspecialidade() + "<br/>");
                out.println("Contato: " + m.getContato() + "<br/>");
            }
            return;
        }

        // 4. Lógica para LISTAR TODOS (Ação Padrão)
        List<Medico> medicos = RepositorioMedico.lerTudo();

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h1>Médicos cadastrados</h1>");
            out.println("<a href='medico.jsp'>Cadastrar novo médico</a><br/>");
            out.println("<a href='index.html'>voltar para o index</a><br/>");
            out.println("<table border='1'>");
            out.println("<tr><td>CRM</td><td>Nome</td><td>Especialidade</td><td>Contato</td><td>Ações</td></tr>");

            for (Medico m : medicos) {
                String crmLink = m.getCrm() != null ? m.getCrm() : "";
                
                out.println("<tr>");
                out.println("<td>" + m.getCrm() + "</td>");
                out.println("<td>" + m.getNome() + "</td>");
                out.println("<td>" + m.getEspecialidade() + "</td>");
                out.println("<td>" + m.getContato() + "</td>");
                out.println("<td>"
                        + "<a href='Medicos?crm=" + crmLink + "'>detalhe</a> "
                        + "<a href='Medicos?crm=" + crmLink + "&op=alterar'>alterar</a> "
                        + "<a href='Medicos?crm=" + crmLink + "&op=deletar'>deletar</a>"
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
        
        String crm = request.getParameter("crm");
        String nome = request.getParameter("nome");
        String especialidade = request.getParameter("especialidade"); // Equivalente ao planoSaude do Paciente
        String contato = request.getParameter("contato");

        // Criação do objeto Medico, espelhando a criação do Paciente
        Medico m = new Medico(crm, nome, especialidade, contato);

        if (op != null && op.equals("alterar")) {
            RepositorioMedico.atualizar(m);
        } else {
            RepositorioMedico.inserir(m);
        }

        // Redireciona para o GET de listagem, para mostrar o resultado e limpar o POST
        response.sendRedirect("Medicos");
    }
}