/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

public class Medico {
    private String crm;
    private String nome;
    private String especialidade;
    private String contato;
    
     public Medico(String crm, String nome, String especialidade, String contato) {
        this.crm = crm;
        this.nome = nome;
        this.especialidade = especialidade;
        this.contato = contato;
    }
// get: le o conteudo da variavel

    public String getCrm() {
        return crm;
    }
// set modifica o valor da variavel

    public void setCrm(String crm) {
        this.crm = crm;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }
}
