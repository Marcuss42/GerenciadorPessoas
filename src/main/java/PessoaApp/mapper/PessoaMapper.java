package PessoaApp.mapper;

import PessoaApp.dto.inputs.PessoaInputDTO;
import PessoaApp.dto.outputs.PessoaOutputDTO;
import PessoaApp.model.Pessoa;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PessoaMapper {

    private static final ModelMapper modelMapper = new ModelMapper();

    // DTO input → entidade
    public static Pessoa parsePessoa(PessoaInputDTO dto) {
//        Pessoa pessoa = modelMapper.map(dto, Pessoa.class);
        Pessoa pessoa = Pessoa.builder()
                .name(dto.getName())
                .age(dto.getAge())
                .build();

        if (dto.getEnderecos() != null) {
            pessoa.setEnderecos(
                    dto.getEnderecos().stream()
                            .map(e -> EnderecoMapper.parseEndereco(e, pessoa))
                            .toList()
            );
        }
        return pessoa;
    }

    // entidade → DTO output
    public static PessoaOutputDTO parseDTO(Pessoa pessoa) {
        return modelMapper.map(pessoa, PessoaOutputDTO.class);
    }

    // lista de entidades → lista de DTOs de output
    public static List<PessoaOutputDTO> parseDTO(List<Pessoa> pessoas) {
        return pessoas.stream()
                .map(PessoaMapper::parseDTO)
                .toList();
    }
}