/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

// classe criada para paciente
public class Paciente {

    private String cpf;
    private String nome;
    private String contato;
    private String planoSaude;

    public Paciente(String cpf, String nome, String contato, String planoSaude) {
        this.cpf = cpf;
        this.nome = nome;
        this.contato = contato;
        this.planoSaude = planoSaude;
    }
// get

    public String getCpf() {
        return cpf;
    }
// set

    public void setCpf(String cpf) { // nao esquecer de passar o parametro
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getPlanoSaude() {
        return planoSaude;
    }

    public void setPlanoSaude(String planoSaude) {
        this.planoSaude = planoSaude;
    }
}

// construtor que inicia os atributos da classe paciente (caracteristicas)

