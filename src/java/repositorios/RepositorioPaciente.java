/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorios;

import classes.Paciente;
import java.util.ArrayList;
import java.util.List;

public class RepositorioPaciente {
    
    // criar a lista chamada pacientes
    public static List<Paciente> pacientes;
    
    static{ // estatica pq nao muda
        pacientes = new ArrayList<>(); // criando a lista
    }
    public static void inserir(Paciente p){
        RepositorioPaciente.pacientes.add(p);
    }
    public static void atualizar(Paciente p){
        for(Paciente fAux: pacientes){
            if (fAux.getCpf().equals(p.getCpf())) {
                    fAux.setNome(p.getNome());
                    fAux.setContato(p.getContato());
                    fAux.setPlanoSaude(p.getPlanoSaude());
                return;
            }
        }
    }
    public static Paciente ler(String cpf){
        for(Paciente fAux: pacientes){
            if(fAux.getCpf().equals(cpf)){
                Paciente clone = new Paciente(
                fAux.getCpf(),
                fAux.getNome(),
                fAux.getContato(),
                fAux.getPlanoSaude()
                );
                
                clone.setCpf(cpf);
                return clone;
            }
        }
        return null;   
    }
    public static void deletar(String cpf){
        for (Paciente fAux: pacientes){
            if(fAux.getCpf().equals(cpf)){
                pacientes.remove(fAux);
                
                return;
            }
        }
        
    }
    public static List<Paciente> lerTudo(){
        return pacientes;
    }
}
