package PessoaApp.mapper;

import PessoaApp.dto.inputs.EnderecoInputDTO;
import PessoaApp.dto.outputs.EnderecoOutputDTO;
import PessoaApp.model.Endereco;
import PessoaApp.model.Pessoa;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EnderecoMapper {
    private static final ModelMapper modelMapper = new ModelMapper();

    // DTO input → entidade
    public static Endereco parseEndereco(EnderecoInputDTO dto, Pessoa pessoa) {
        Endereco endereco = modelMapper.map(dto, Endereco.class);
        endereco.setPessoa(pessoa); // garante o vínculo bidirecional
        return endereco;
    }

    // entidade → DTO output
    public static EnderecoOutputDTO parseDTO(Endereco endereco) {
        return modelMapper.map(endereco, EnderecoOutputDTO.class);
    }

    // lista de entidades → lista de DTOs
    public static List<EnderecoOutputDTO> parseDTO(List<Endereco> enderecos) {
        return enderecos.stream()
                .map(EnderecoMapper::parseDTO)
                .collect(Collectors.toList());
    }
}
