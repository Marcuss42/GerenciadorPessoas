package PessoaApp.dto.outputs;

import lombok.Data;

@Data
public class EnderecoOutputDTO {

    private Long id;
    private String rua;
    private String numero;
    private String cidade;
    private String estado;
    private String cep;
}