package controles;

import classes.IndicadorExame;
import repositorios.RepositorioExame; // Assumindo que RepositorioExame gerencia IndicadorExame
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "IndicadoresExame", urlPatterns = {"/IndicadoresExame"})
public class CadastroIndicadorExame extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigoParam = request.getParameter("codigo");
        String op = request.getParameter("op");
        
        // Convertendo o código para int, se fornecido e válido.
        int codigo = -1;
        if (codigoParam != null) {
            try {
                codigo = Integer.parseInt(codigoParam);
            } catch (NumberFormatException e) {
                response.sendRedirect("IndicadoresExame");
                return;
            }
        }

        // 1. Lógica para DELETAR
        if (op != null && op.equals("deletar") && codigoParam != null) {
            // A conversão já ocorreu acima
            RepositorioExame.deletar(codigo);

            // Redireciona para evitar re-submissão e limpa a URL (PRG)
            response.sendRedirect("IndicadoresExame"); 
            return;
        }

        // 2. Lógica para ALTERAR (HTML gerado aqui - Servlet Puro)
        if (op != null && op.equals("alterar") && codigoParam != null) {
            // A conversão já ocorreu acima
            IndicadorExame i = RepositorioExame.ler(codigo);
            
            if (i == null) {
                response.sendRedirect("IndicadoresExame");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Alterar Indicador de Exame</h1>");
                out.println("<a href='IndicadoresExame'>voltar</a><br/>");
                out.println("<form method='post' action='IndicadoresExame'>");
                out.println("<input type='hidden' name='op' value='alterar'/>");
                out.println("Código: <input type='text' name='codigo' value='" + i.getCodigo() + "' readonly/><br/>");
                out.println("Indicador: <input type='text' name='indicador' value='" + i.getIndicador() + "'/><br/>");
                out.println("Descrição: <input type='text' name='descricao' value='" + i.getDescricao() + "'/><br/>");
                out.println("Valor mínimo: <input type='number' step='0.01' name='minValorReferencia' value='" + i.getMinValorReferencia() + "'/><br/>");
                out.println("Valor máximo: <input type='number' step='0.01' name='maxValorReferencia' value='" + i.getMaxValorReferencia() + "'/><br/>");
                out.println("<button>Alterar</button>");
                out.println("</form>");
            }
            return;
        }

        // 3. Lógica para EXIBIR DETALHES (Se 'codigo' vier sem 'op')
        if (codigoParam != null) {
            // A conversão já ocorreu acima
            IndicadorExame i = RepositorioExame.ler(codigo);

            if (i == null) {
                response.sendRedirect("IndicadoresExame");
                return;
            }
            
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Dados do Indicador de Exame</h1>");
                out.println("<a href='IndicadoresExame'>voltar</a><br/>");
                out.println("Código: " + i.getCodigo() + "<br/>"); 
                out.println("Indicador: " + i.getIndicador() + "<br/>");
                out.println("Descrição: " + i.getDescricao() + "<br/>");
                out.println("Valor mínimo: " + i.getMinValorReferencia() + "<br/>");
                out.println("Valor máximo: " + i.getMaxValorReferencia() + "<br/>");
            }
            return;
        }

        // 4. Lógica para LISTAR TODOS (Ação Padrão)
        List<IndicadorExame> indicadores = RepositorioExame.lerTudo();

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h1>Indicadores de Exame cadastrados</h1>");
            out.println("<a href='indicadorExame.jsp'>Cadastrar novo indicador</a><br/>"); 
            out.println("<a href='index.html'>voltar para o index</a><br/>");
            out.println("<table border='1'>");
            out.println("<tr><td>Código</td><td>Indicador</td><td>Descrição</td><td>Min</td><td>Max</td><td>Ações</td></tr>");

            for (IndicadorExame i : indicadores) {
                out.println("<tr>");
                out.println("<td>" + i.getCodigo() + "</td>");
                out.println("<td>" + i.getIndicador() + "</td>");
                out.println("<td>" + i.getDescricao() + "</td>");
                out.println("<td>" + i.getMinValorReferencia() + "</td>");
                out.println("<td>" + i.getMaxValorReferencia() + "</td>");
                out.println("<td>"
                        + "<a href='IndicadoresExame?codigo=" + i.getCodigo() + "'>detalhe</a> " 
                        + "<a href='IndicadoresExame?codigo=" + i.getCodigo() + "&op=alterar'>alterar</a> "
                        + "<a href='IndicadoresExame?codigo=" + i.getCodigo() + "&op=deletar'>deletar</a>"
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

        // Conversão de parâmetros (int e double)
        int codigo;
        double minValorReferencia;
        double maxValorReferencia;
        
        try {
            codigo = Integer.parseInt(request.getParameter("codigo"));
            minValorReferencia = Double.parseDouble(request.getParameter("minValorReferencia"));
            maxValorReferencia = Double.parseDouble(request.getParameter("maxValorReferencia"));
        } catch (NumberFormatException e) {
             response.sendRedirect("IndicadoresExame"); 
             return;
        }
        
        String indicador = request.getParameter("indicador");
        String descricao = request.getParameter("descricao");

        IndicadorExame i = new IndicadorExame(codigo, indicador, descricao, minValorReferencia, maxValorReferencia);

        if (op != null && op.equals("alterar")) {
            RepositorioExame.atualizar(i);
        } else {
            RepositorioExame.inserir(i);
        }

        // Redireciona para o GET de listagem, para mostrar o resultado e limpar o POST (PRG)
        response.sendRedirect("IndicadoresExame"); 
    }
}