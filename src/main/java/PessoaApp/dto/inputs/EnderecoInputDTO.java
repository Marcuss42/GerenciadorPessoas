package PessoaApp.dto.inputs;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EnderecoInputDTO {

    @NotBlank
    private String rua;

    @NotBlank
    private String numero;

    @NotBlank
    private String cidade;

    @NotBlank
    private String estado;

    @NotBlank
    private String cep;
}
