package br.com.aws.SpringBootAws.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioDTO {

    public record UsuarioRequest(@NotBlank(message = "Nome é obrigatorio") String nome,
                                 @NotBlank(message = "Email é obrigatorio") @Email(message = "Email invalido") String email,
                                 @NotBlank(message = "Senha é obrigatória") @Size(min = 6, message = "Senha deve ter no minimo 6 caracteres") String senha) {
    }

    public record UsuarioResponse(String id, String nome, String email) {
    }

}
