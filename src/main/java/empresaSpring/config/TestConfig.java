package empresaSpring.config;

import empresaSpring.entities.Cargo;
import empresaSpring.entities.Colaborador;
import empresaSpring.entities.Setor;
import empresaSpring.repositories.CargoRepository;
import empresaSpring.repositories.ColaboradorRepository;
import empresaSpring.repositories.SetorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner{

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private ColaboradorRepository colaboradorRepository;

    @Autowired
    private SetorRepository setorRepository;

    @Override
    public void run(String... args) throws Exception {

        Setor s1 = new Setor(null, "Comercial");
        Setor s2 = new Setor(null, "Administrativo");
        Setor s3 = new Setor(null, "Financeiro");
        setorRepository.saveAll(Arrays.asList(s1, s2, s3));

        Cargo cg1 = new Cargo(null, "Vendedor externo", "Representante Comercial", s1);
        Cargo cg2 = new Cargo(null, "Gerencia equipe de todos os setores", "Gerente Geral", s2);
        Cargo cg3 = new Cargo(null, "Gerencia finanças da empresa", "Gerente Financeiro", s3);
        cargoRepository.saveAll(Arrays.asList(cg1, cg2, cg3));

        Colaborador c1 = new Colaborador(null, "João Freitas", "235.541.486-58", LocalDate.parse("1987-01-26"), cg1);
        Colaborador c2 = new Colaborador(null, "Patrícia Almeida", "147.963.258-05", LocalDate.parse("1983-06-14"), cg2);
        Colaborador c3 = new Colaborador(null, "Suzane Gonçalves", "596.254.002-90", LocalDate.parse("1992-12-28"), cg3);
        colaboradorRepository.saveAll(Arrays.asList(c1, c2, c3));


    }
}
