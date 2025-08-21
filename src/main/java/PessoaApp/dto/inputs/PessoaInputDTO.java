package PessoaApp.dto.inputs;

import PessoaApp.annotation.NoNumbers;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class PessoaInputDTO {

    @NotNull
    @NoNumbers
    private String name;

    @NotNull
    @Min(value = 0, message = "A idade não pode ser negativa")
    @Max(value = 150, message = "A idade não pode ser maior que 150")
    private Integer age;

    @Valid
    private List<EnderecoInputDTO> enderecos;
}
