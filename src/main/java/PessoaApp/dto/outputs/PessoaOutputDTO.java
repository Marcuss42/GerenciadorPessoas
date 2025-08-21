package PessoaApp.dto.outputs;

import lombok.Data;

import java.util.List;

@Data
public class PessoaOutputDTO {

    private Long id;
    private String name;
    private Integer age;
    private List<EnderecoOutputDTO> enderecos;
}