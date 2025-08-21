package PessoaApp.service;

import PessoaApp.dto.inputs.PessoaInputDTO;
import PessoaApp.dto.outputs.PessoaOutputDTO;
import PessoaApp.mapper.PessoaMapper;
import PessoaApp.utils.NormalizeUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import PessoaApp.exception.NotFoundException;
import PessoaApp.model.Pessoa;
import PessoaApp.repository.PessoaRepository;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PessoaService {
    private final PessoaRepository pessoaRepository;

    public PessoaOutputDTO createPessoa(PessoaInputDTO pessoaInput){
        NormalizeUtils.normalizePessoa(pessoaInput);
        if (pessoaInput.getEnderecos() == null)
            pessoaInput.setEnderecos(new ArrayList<>());
        Pessoa pessoaModel = PessoaMapper.parsePessoa(pessoaInput);
        return PessoaMapper.parseDTO(pessoaRepository.save(pessoaModel));
    }

    public PessoaOutputDTO updatePessoa(Long id, PessoaInputDTO novaPessoa) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nenhuma pessoa encontrada com esse ID"));

        for (Field field : PessoaInputDTO.class.getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object valor = field.get(novaPessoa);
                if (valor != null) {
                    Field campoEntity = Pessoa.class.getDeclaredField(field.getName());
                    campoEntity.setAccessible(true);
                    campoEntity.set(pessoa, valor);
                }
            } catch (NoSuchFieldException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        Pessoa pessoaAtualizada = pessoaRepository.save(pessoa);
        return PessoaMapper.parseDTO(pessoaAtualizada);
    }

    public void deleteById(Long id){
        pessoaRepository.findById(id).orElseThrow(() -> new NotFoundException("Nenhuma pessoa encontrada com esse ID"));
        pessoaRepository.deleteById(id);
    }

    public PessoaOutputDTO findById(Long id){
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nenhuma pessoa encontrada com esse ID"));
        return PessoaMapper.parseDTO(pessoa);
    }

    public List<PessoaOutputDTO> findByFiltro(PessoaInputDTO filtroPessoa, boolean useAnd) {
        Specification<Pessoa> spec = null;

        for (Field field : PessoaInputDTO.class.getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(filtroPessoa);
                if (value != null) {
                    Specification<Pessoa> fieldSpec = (root, query, cb) -> {
                        if (value instanceof String)
                            return cb.like(cb.lower(root.get(field.getName())), "%" + ((String) value).toLowerCase().trim() + "%");
                        if (value instanceof List<?>)
                            return null;
                        return cb.equal(root.get(field.getName()), value);

                    };
                    if (spec == null) spec = fieldSpec;
                    spec = useAnd ? spec.and(fieldSpec) : spec.or(fieldSpec);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        if (spec == null) return PessoaMapper.parseDTO(pessoaRepository.findAll());

        List<Pessoa> pessoas = pessoaRepository.findAll(spec);

        return Optional.of(PessoaMapper.parseDTO(pessoas))
                .filter(list -> !list.isEmpty())
                .orElseThrow(() -> new NotFoundException("Nenhuma pessoa encontrada com estes filtros"));
    }
}
