package dev.eduardo.gerenciador.dto;

import dev.eduardo.gerenciador.domain.Aluno;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record AlunoRequest(

        @NotBlank(message = "O campo nome é obrigatório")
        @Size(max = 150, message = "O campo nome deve ter no máximo 150 caracteres")

        String nome,

        @Past(message = "A data de nascimento deve ser uma data passada")
        LocalDate dataNascimento,

        @Pattern(regexp = "[MF]", message = "O campo sexo deve ser 'M' ou 'F'")
        String sexo,

        @Size(max = 30, message = "O campo telefone deve ter no máximo 30 caracteres")
        String telefone,

        @Size(max = 30, message = "O campo celular deve ter no máximo 30 caracteres")
        String celular,

        @Email(message = "email inválido")
        @Size(max = 150, message = "O campo email deve ter no máximo 150 caracteres")
        String email,

        String observacao,

        @Size(max = 150, message = "O campo endereco deve ter no máximo 150 caracteres")
        String endereco,

        @Size(max = 10, message = "O campo numero deve ter no máximo 10 caracteres")
        String numero,

        @Size(max = 50, message = "O campo complemento deve ter no máximo 50 caracteres")
        String complemento,

        @Size(max = 50, message = "O campo bairro deve ter no máximo 50 caracteres")
        String bairro,

        @Size(max = 50, message = "O campo cidade deve ter no máximo 50 caracteres")
        String cidade,

        @Size(max = 2, message = "O campo estado deve ter no máximo 2 caracteres")
        String estado,

        @Size(max = 20, message = "O campo cep deve ter no máximo 20 caracteres")
        String cep
) {

    public Aluno toEntity() {
        Aluno aluno = new Aluno();
        preencher(aluno);
        return aluno;
    }

    public void preencher(Aluno aluno) {
        aluno.setNome(nome);
        aluno.setDataNascimento(dataNascimento);
        aluno.setSexo(sexo);
        aluno.setTelefone(telefone);
        aluno.setCelular(celular);
        aluno.setEmail(email);
        aluno.setObservacao(observacao);
        aluno.setEndereco(endereco);
        aluno.setNumero(numero);
        aluno.setComplemento(complemento);
        aluno.setBairro(bairro);
        aluno.setCidade(cidade);
        aluno.setEstado(estado);
        aluno.setCep(cep);
    }
}