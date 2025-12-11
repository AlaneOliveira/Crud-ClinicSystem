/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorios;

import classes.IndicadorExame;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Maria
 */
public class RepositorioExame {
    
    // lista que vai armazenar todos os indicadores de exame cadastrados
    public static List<IndicadorExame> exames; // Alterado para public static (como em RepositorioPaciente)
    
    static {
        // criação da lista de exames
        exames = new ArrayList<>();
    }
    
    // método para inserir um novo exame
    public static void inserir(IndicadorExame e) {
        RepositorioExame.exames.add(e);
    }

    // método para atualizar informações de um exame existente
    public static void atualizar(IndicadorExame e) {
        for (IndicadorExame fAux : exames) {
            // Comparação de int (código)
            if (fAux.getCodigo() == e.getCodigo()) {
                fAux.setIndicador(e.getIndicador());
                fAux.setDescricao(e.getDescricao());
                fAux.setMinValorReferencia(e.getMinValorReferencia());
                fAux.setMaxValorReferencia(e.getMaxValorReferencia());
                return;
            }
        }
    }

    // método para buscar (ler) um exame pelo código
    public static IndicadorExame ler(int codigo) {
        for (IndicadorExame fAux : exames) {
            if (fAux.getCodigo() == codigo) {
                IndicadorExame clone = new IndicadorExame(
                    fAux.getCodigo(),
                    fAux.getIndicador(),
                    fAux.getDescricao(),
                    fAux.getMinValorReferencia(),
                    fAux.getMaxValorReferencia()
                );
                
                // Replicando a linha redundante de setar a chave primária do Paciente
                clone.setCodigo(codigo); 
                
                return clone;
            }
        }
        return null;
    }

    // método para deletar um exame pelo código
    public static void deletar(int codigo) {
        // Alterado para o loop for-each com remove (como em RepositorioPaciente)
        for (IndicadorExame fAux : exames) {
            // Comparação de int (código)
            if (fAux.getCodigo() == codigo) {
                exames.remove(fAux);
                
                return;
            }
        }
    }

    // método para retornar todos os exames cadastrados
    public static List<IndicadorExame> lerTudo() {
        return exames;
    }
}