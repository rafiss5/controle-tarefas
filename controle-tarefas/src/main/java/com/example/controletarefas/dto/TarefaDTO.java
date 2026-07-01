package com.example.controletarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class TarefaDTO {

    @NotBlank(message = "O titulo e obrigatorio")
    @Size(min = 3, max = 100, message = "O titulo deve ter entre 3 e 100 caracteres")
    private String titulo;

    @NotBlank(message = "A descricao e obrigatoria")
    @Size(max = 255, message = "A descricao deve ter no maximo 255 caracteres")
    private String descricao;

    @NotBlank(message = "O status e obrigatorio")
    @Pattern(regexp = "PENDENTE|CONCLUIDA", message = "O status deve ser PENDENTE ou CONCLUIDA")
    private String status;

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}