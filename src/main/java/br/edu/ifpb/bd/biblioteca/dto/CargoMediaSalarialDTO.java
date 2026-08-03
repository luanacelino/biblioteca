package br.edu.ifpb.bd.biblioteca.dto;

import java.math.BigDecimal;

/**
 * DTO usado por FuncionarioDAO.listarMediaSalarioPorCargo() (Item 2).
 * JOIN entre funcionario e cargo, com GROUP BY + AVG + COUNT + ORDER BY.
 */
public class CargoMediaSalarialDTO {

    private String nomeCargo;
    private BigDecimal mediaSalario;
    private Long quantidadeFuncionarios;

    public CargoMediaSalarialDTO() {
    }

    public CargoMediaSalarialDTO(String nomeCargo, BigDecimal mediaSalario, Long quantidadeFuncionarios) {
        this.nomeCargo = nomeCargo;
        this.mediaSalario = mediaSalario;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }

    public String getNomeCargo() {
        return nomeCargo;
    }

    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }

    public BigDecimal getMediaSalario() {
        return mediaSalario;
    }

    public void setMediaSalario(BigDecimal mediaSalario) {
        this.mediaSalario = mediaSalario;
    }

    public Long getQuantidadeFuncionarios() {
        return quantidadeFuncionarios;
    }

    public void setQuantidadeFuncionarios(Long quantidadeFuncionarios) {
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }

}
