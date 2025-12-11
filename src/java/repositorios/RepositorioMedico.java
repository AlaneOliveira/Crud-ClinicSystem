/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorios;

import classes.Medico;
import java.util.ArrayList;
import java.util.List;

// organizador de medicos
public class RepositorioMedico {
    
    // nome para a lista medicos da classe Medico
    private static List<Medico> medicos;
    
    static{
        // criacao da lista armazenada em medicos
        medicos = new ArrayList<>();
    }
    
    public static void inserir(Medico m){ // cria um item para a classe Medico
        RepositorioMedico.medicos.add(m); // pegue a lista medicos e insira um m nessa lista que esta em repositoriomedico
    }
    public static void atualizar(Medico m){ // atualizar info já recebidas
        // criacao do crud para a classe Medico (atualizar)
        // pega a fAux e armazena na lista chamada fugitivos, sem pegar o indice
        for (Medico fAux: medicos){
            if(fAux.getCrm().equals(m.getCrm())){ // equals compara se o conteudo da string é igual
                fAux.setNome(m.getNome());
                fAux.setEspecialidade(m.getEspecialidade());
                fAux.setContato(m.getContato());
                
                return; 
            }
        }
        
    }
    public static Medico ler(String crm) {
    // percorre toda a lista de médicos
    for (Medico fAux : medicos) {

        // compara o CRM recebido (parâmetro) com o CRM de cada médico da lista
        if (fAux.getCrm().equals(crm)) {

            // cria uma nova cópia (clone) do médico encontrado
            // isso é melhor do que retornar o objeto original, 
            // porque evita alterações acidentais fora do repositório
            // Assumindo o construtor: Medico(crm, nome, especialidade, contato)
            Medico clone = new Medico(
                fAux.getCrm(), 
                fAux.getNome(), 
                fAux.getEspecialidade(), 
                fAux.getContato()
            );

            // retorna o clone do médico encontrado
            return clone;
        }
    }

    // se não encontrou nenhum médico com esse CRM, retorna null
    return null;
}
    
    public static void deletar(String crm) {
        // ATENÇÃO: É perigoso remover iterando com for-each. 
        // Embora funcione com 'return', um Iterator é mais seguro. 
        // Mantendo o for-each com 'return' para replicar o padrão.
        
        // percorre a lista de médicos
        for (Medico fAux : medicos) {

            // verifica se o CRM do médico atual é igual ao informado
            if (fAux.getCrm().equals(crm)) {

                // remove o médico correspondente da lista
                medicos.remove(fAux);

                // encerra o método depois de remover (evita erro de modificação)
                return;
            }
        }
    }
    public static List<Medico> lerTudo(){ // cria uma lista chamada lertudo
        // O ideal seria retornar uma cópia para evitar modificações externas (Imutabilidade), mas mantemos o padrão:
        return medicos; // retorna a lista de medicos
    }
}