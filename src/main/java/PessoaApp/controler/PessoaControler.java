package PessoaApp.controler;

import PessoaApp.dto.inputs.PessoaInputDTO;
import PessoaApp.dto.outputs.PessoaOutputDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import PessoaApp.service.PessoaService;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("pessoa")
@RequiredArgsConstructor
public class PessoaControler {
    private final PessoaService pessoaService;

    @GetMapping("{id}")
    public ResponseEntity<PessoaOutputDTO> info(@PathVariable Long id){
        PessoaOutputDTO pessoa = pessoaService.findById(id);
        return ResponseEntity.ok(pessoa);
    }

    @PostMapping("create")
    public ResponseEntity<PessoaOutputDTO> create(@RequestBody @Valid PessoaInputDTO pessoa){
        PessoaOutputDTO novaPessoa = pessoaService.createPessoa(pessoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPessoa);
    }

    @PostMapping("search")
    public ResponseEntity<List<PessoaOutputDTO>> search(
            @RequestBody(required = false) PessoaInputDTO pessoaFiltro, @RequestParam(defaultValue = "AND") String mode
    ) {
        boolean useAnd = "AND".equalsIgnoreCase(mode);
        pessoaFiltro = pessoaFiltro == null ? new PessoaInputDTO() : pessoaFiltro;
        return ResponseEntity.ok(pessoaService.findByFiltro(pessoaFiltro, useAnd));
    }

    @PatchMapping("update/{id}")
    public ResponseEntity<PessoaOutputDTO> update(@PathVariable @Valid Long id, @RequestBody @Valid PessoaInputDTO pessoaInputDTO) {
        PessoaOutputDTO novaPessoa = pessoaService.updatePessoa(id, pessoaInputDTO);
        return ResponseEntity.ok(novaPessoa);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable @Valid Long id){
        pessoaService.deleteById(id);
        return ResponseEntity.ok("Pessoa com id " + id + " foi deletada com sucesso.");
    }
}