package api.java.leiturabancodedados.api_leitura;

import api.java.leiturabancodedados.api_leitura.Pessoa;
import api.java.leiturabancodedados.api_leitura.repository.PessoaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class PessoaController {
    private final PessoaRepository repository;

    public PessoaController(PessoaRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/pessoas")
    public List<Pessoa> listarPessoas() {
        return repository.findAll();
    }


    @PutMapping("/pessoas/{id}")
    public Pessoa atualizarPessoa(@PathVariable String id, @RequestBody Pessoa novaPessoa) {
        Optional<Pessoa> pessoaExistente = repository.findById(id);
        if (pessoaExistente.isPresent()) {
            Pessoa pessoa = pessoaExistente.get();
            pessoa.setNome(novaPessoa.getNome());
            pessoa.setIdade(novaPessoa.getIdade());
            pessoa.setCidade(novaPessoa.getCidade());
            pessoa.setProfissao(novaPessoa.getProfissao());
            pessoa.setEmail(novaPessoa.getEmail());
            return repository.save(pessoa);
        } else {
            throw new RuntimeException("Pessoa não encontrada");
        }
    }
}
