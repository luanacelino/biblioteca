package br.edu.ifpb.bd.biblioteca.model;

public class Funcionario {

    private Integer idFuncionario;
    private String nome;
    private Integer salario;
    private Integer idCargo;

    public Funcionario() {
    }

    public Funcionario(Integer idFuncionario, String nome, Integer salario, Integer idCargo) {
        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.salario = salario;
        this.idCargo = idCargo;
    }

    public Integer getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(Integer idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getSalario() {
        return salario;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public Integer getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(Integer idCargo) {
        this.idCargo = idCargo;
    }

}
