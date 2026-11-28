package br.pucminas.sistemamatricula.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;

public record CurriculoRequest(
        @NotBlank(message = "Informe o semestre")
        @Pattern(regexp = "[0-9]{4}/[12]", message = "O semestre deve estar no formato AAAA/1 ou AAAA/2") String semestre,
        @NotNull(message = "Informe as disciplinas") List<String> disciplinaIds) {
}
