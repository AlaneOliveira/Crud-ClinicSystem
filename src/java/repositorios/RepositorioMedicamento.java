/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorios;

import classes.Medicamento;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Maria
 */
public class RepositorioMedicamento {
    
    // lista que vai armazenar todos os medicamentos cadastrados
    public static List<Medicamento> medicamentos; // Mudado para public static (como em RepositorioPaciente)
    
    static {
        // criação da lista de medicamentos
        medicamentos = new ArrayList<>();
    }
    
    // método para inserir um novo medicamento na lista
    public static void inserir(Medicamento m) {
        RepositorioMedicamento.medicamentos.add(m);
    }

    // método para atualizar informações de um medicamento já existente
    public static void atualizar(Medicamento m) {
        for (Medicamento fAux : medicamentos) {
            // Assumindo que getCodigo é o equivalente ao getCpf e é int
            if (fAux.getCodigo() == m.getCodigo()) { 
                fAux.setNome(m.getNome());
                fAux.setDosagem(m.getDosagem()); 
                fAux.setTipoDosagem(m.getTipoDosagem());
                fAux.setDescricao(m.getDescricao());
                fAux.setObservacao(m.getObservacao());
                return;
            }
        }
    }

    // método para buscar (ler) um medicamento pelo código
    public static Medicamento ler(int codigo) {
        for (Medicamento fAux : medicamentos) {
            if (fAux.getCodigo() == codigo) {
                Medicamento clone = new Medicamento(
                    fAux.getCodigo(),
                    fAux.getNome(),
                    fAux.getDosagem(),
                    fAux.getTipoDosagem(),
                    fAux.getDescricao(),
                    fAux.getObservacao()
                );
                
                // Replicando a linha redundante de setar a chave primária do Paciente
                clone.setCodigo(codigo); 
                
                return clone;
            }
        }
        return null;
    }

    // método para deletar um medicamento da lista pelo código
    public static void deletar(int codigo) {
        // Mudado para o loop for-each com remove (como em RepositorioPaciente)
        for (Medicamento fAux: medicamentos){
            if(fAux.getCodigo() == codigo){
                medicamentos.remove(fAux);
                
                return;
            }
        }
    }

    // método para retornar a lista completa de medicamentos
    public static List<Medicamento> lerTudo() {
        return medicamentos;
    }
}