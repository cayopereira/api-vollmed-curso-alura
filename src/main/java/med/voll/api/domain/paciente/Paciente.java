package med.voll.api.domain.paciente;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.domain.endereco.Endereco;


@Table(name = "pacientes")
@Entity(name = "Paciente")
@Getter
@NoArgsConstructor // construtor default, sem argumentos, que a JPA exige em todas as entidades
@AllArgsConstructor // recebe todos os atributos da classe como parametros
@EqualsAndHashCode(of = "id") // vai gerar o equals em cima do id, e nao todos os atributos
public class Paciente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) //banco de dados gera automaticamente ID único
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;

    @Embedded //faz considerar que no banco de dados os campos da classe Endereco fazem parte da tabela medicos
    private Endereco endereco;

    private Boolean ativo;

    public Paciente(DadosCadastroPaciente dados){
        this.ativo = true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.cpf = dados.cpf();
        this.endereco = new Endereco(dados.endereco());
    }

    public void atualizarInformacoes(@Valid DadosAtualizacaoPaciente dados) {
        if (dados.nome() != null){
            this.nome = dados.nome();
        }
        if (dados.telefone() != null){
            this.telefone = dados.telefone();
        }
        if (dados.endereco() != null){
            this.endereco.atualizarInformacoes(dados.endereco());
        }
    }

    public void excluir() {
        this.ativo = false;
    }
}
