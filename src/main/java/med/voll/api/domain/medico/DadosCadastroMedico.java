package med.voll.api.domain.medico;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.domain.endereco.DadosEndereco;

public record DadosCadastroMedico(
        @NotBlank // verifica se não é nulo e nem vazio
        String nome,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String telefone,
        @NotBlank
        @Pattern(regexp = "\\d{4,6}")
        String crm,
        @NotNull // não seria NotBlank porque NotBlank é só para String
        Especialidade especialidade,
        @NotNull
        @Valid //como DadosEndereco é um outro DTO, passamos o Valid para que ele valide o conteúdo deste outro DTO
                // Dentro de DadosEndereco passaremos outras anotações de validação
        DadosEndereco endereco) {
}
