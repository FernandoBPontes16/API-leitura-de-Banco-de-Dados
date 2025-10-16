package api.java.leiturabancodedados.api_leitura.repository;

import api.java.leiturabancodedados.api_leitura.Pessoa;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PessoaRepository extends MongoRepository<Pessoa, String> {

}
